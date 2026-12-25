const { randomBytes, scrypt, timingSafeEqual } = require('node:crypto');
const { promisify } = require('node:util');

const scryptAsync = promisify(scrypt);
const HASH_BYTES = 64;
const SALT_BYTES = 16;
const SCRYPT_OPTIONS = { N: 16384, r: 8, p: 1, maxmem: 64 * 1024 * 1024 };

function isValidPassword(password) {
  return typeof password === 'string' &&
    password.length >= 8 &&
    password.length <= 128 &&
    Buffer.byteLength(password, 'utf8') <= 256;
}

async function hashPassword(password) {
  if (!isValidPassword(password)) throw new TypeError('Password must be 8 to 128 characters.');
  const salt = randomBytes(SALT_BYTES);
  const hash = await scryptAsync(password, salt, HASH_BYTES, SCRYPT_OPTIONS);
  return { algorithm: 'scrypt', salt: salt.toString('base64'), hash: hash.toString('base64') };
}

async function verifyPassword(password, stored) {
  if (typeof password !== 'string' || !stored || stored.algorithm !== 'scrypt') return false;
  const salt = Buffer.from(stored.salt || '', 'base64');
  const expectedHash = Buffer.from(stored.hash || '', 'base64');
  if (salt.length !== SALT_BYTES || expectedHash.length !== HASH_BYTES) return false;
  const actualHash = await scryptAsync(password, salt, HASH_BYTES, SCRYPT_OPTIONS);
  return timingSafeEqual(actualHash, expectedHash);
}

module.exports = { hashPassword, isValidPassword, verifyPassword };
