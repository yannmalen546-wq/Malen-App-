# Phone-number password sign-in

Phone-password accounts use the existing Firebase Authentication user ID, so
their records remain in the same Firestore account. Passwords are hashed with
scrypt in a server-only Firestore collection; the browser never reads password
credentials.

## Deploy the backend

Firebase Cloud Functions require the Firebase project to use the Blaze
pay-as-you-go plan. Google may charge for usage beyond included quotas.

1. Install the Firebase CLI and authenticate with an account that can deploy
   Functions to the `malen-app` project.
2. From the repository root, run `firebase deploy --only functions`.
   The pre-deploy hook runs the password hashing tests.
3. Confirm Phone sign-in is enabled in Firebase Authentication and the app
   domain is listed in Authorized domains.
4. Enable Firestore TTL for `phonePasswordRateLimits` on its `expiresAt` field
   so temporary sign-in throttling records are cleaned up:
   `gcloud firestore fields ttls update expiresAt --collection-group=phonePasswordRateLimits --enable-ttl --project=malen-app`

## Set or recover a phone password

- For an existing account, sign in with its current provider, link and verify
  the phone number by SMS, then set the phone password in Account & Cloud.
- For a new account or a forgotten password, sign in with the phone SMS code
  first, then create or replace the phone password.
- Later sign in with the E.164 phone number (for example, `+85512345678`) and
  the password. Signing out is unchanged.

The phone-password Functions are not active until deployed. Firestore rules
deny browser access to the server-only password and rate-limit collections;
the Functions use the Admin SDK to access them.

The Android WebView also needs the updated native wrapper for reCAPTCHA cookie
and navigation support. Back up local records before installing a replacement
APK; APKs signed with a different key require uninstalling the existing app.
