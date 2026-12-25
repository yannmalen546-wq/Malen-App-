const { createHash } = require('node:crypto');
const { initializeApp } = require('firebase-admin/app');
const { getAuth } = require('firebase-admin/auth');
const { FieldValue, getFirestore } = require('firebase-admin/firestore');
const { HttpsError, onCall } = require('firebase-functions/v2/https');
const { hashPassword, isValidPassword, verifyPassword } = require('./passwords');

initializeApp();

const db = getFirestore();
const phoneCredentials = db.collection('phonePasswordCredentials');
const rateLimits = db.collection('phonePasswordRateLimits');
const E164_PHONE = /^\+[1-9]\d{7,14}$/;
const RATE_WINDOW_MS = 15 * 60 * 1000;
const DUMMY_CREDENTIAL = {
  algorithm: 'scrypt',
  salt: Buffer.alloc(16, 0xa5).toString('base64'),
  hash: Buffer.alloc(64).toString('base64')
};
const callableOptions = {
  region: 'us-central1',
  memory: '256MiB',
  concurrency: 4,
  maxInstances: 10
};

function rateLimitReferences(request, phoneNumber) {
  const keys = [{ key: `phone:${phoneNumber}`, maxAttempts: 10 }];
  const ipAddress = request.rawRequest?.ip;
  if (ipAddress) keys.push({ key: `ip:${ipAddress}`, maxAttempts: 30 });
  return keys.map(({ key, maxAttempts }) => ({
    ref: rateLimits.doc(createHash('sha256').update(key).digest('hex')),
    maxAttempts
  }));
}

async function rejectIfRateLimited(references) {
  const now = Date.now();
  for (const { ref } of references) {
    const snapshot = await ref.get();
    if (Number(snapshot.data()?.blockedUntil || 0) > now) {
      throw new HttpsError('resource-exhausted', 'Too many sign-in attempts. Try again later.');
    }
  }
}

async function recordFailedAttempt(references) {
  const now = Date.now();
  await db.runTransaction(async transaction => {
    const snapshots = await Promise.all(references.map(({ ref }) => transaction.get(ref)));
    snapshots.forEach((snapshot, index) => {
      const { ref, maxAttempts } = references[index];
      const previous = snapshot.data() || {};
      const inWindow = now - Number(previous.windowStartedAt || 0) < RATE_WINDOW_MS;
      const windowStartedAt = inWindow ? Number(previous.windowStartedAt) : now;
      const attempts = inWindow ? Number(previous.attempts || 0) + 1 : 1;
      transaction.set(ref, {
        attempts,
        windowStartedAt,
        blockedUntil: attempts >= maxAttempts ? now + RATE_WINDOW_MS : 0,
        expiresAt: new Date(now + 24 * 60 * 60 * 1000)
      });
    });
  });
}

async function clearFailedAttempts(references) {
  await Promise.all(references.map(({ ref }) => ref.delete()));
}

exports.setPhonePassword = onCall(callableOptions, async request => {
  if (!request.auth) throw new HttpsError('unauthenticated', 'Sign in before setting a phone password.');
  const password = request.data?.password;
  if (!isValidPassword(password)) {
    throw new HttpsError('invalid-argument', 'Password must be 8 to 128 characters.');
  }

  const user = await getAuth().getUser(request.auth.uid);
  if (!user.phoneNumber) {
    throw new HttpsError('failed-precondition', 'Verify and link a phone number before setting a password.');
  }

  const passwordHash = await hashPassword(password);
  await phoneCredentials.doc(user.uid).set({
    ...passwordHash,
    updatedAt: FieldValue.serverTimestamp()
  });
  return { ok: true };
});

exports.loginWithPhonePassword = onCall(callableOptions, async request => {
  const { phoneNumber, password } = request.data || {};
  if (typeof phoneNumber !== 'string' || !E164_PHONE.test(phoneNumber) ||
      typeof password !== 'string' || password.length > 128 ||
      Buffer.byteLength(password, 'utf8') > 256) {
    throw new HttpsError('invalid-argument', 'Enter a valid phone number and password.');
  }

  const references = rateLimitReferences(request, phoneNumber);
  await rejectIfRateLimited(references);

  let user = null;
  try {
    user = await getAuth().getUserByPhoneNumber(phoneNumber);
  } catch (error) {
    if (error.code !== 'auth/user-not-found') throw error;
  }

  const credentialSnapshot = user ? await phoneCredentials.doc(user.uid).get() : null;
  const credential = credentialSnapshot?.exists ? credentialSnapshot.data() : null;
  const validPassword = await verifyPassword(password, credential || DUMMY_CREDENTIAL);
  if (!user || user.disabled || !credential || !validPassword) {
    await recordFailedAttempt(references);
    throw new HttpsError('unauthenticated', 'Phone number or password is incorrect.');
  }

  await clearFailedAttempts(references);
  const customToken = await getAuth().createCustomToken(user.uid);
  return { customToken };
});
