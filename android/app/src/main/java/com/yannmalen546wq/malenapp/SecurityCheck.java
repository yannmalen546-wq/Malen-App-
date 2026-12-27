package com.yannmalen546wq.malenapp;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;

import java.io.File;
import java.security.MessageDigest;

/** Best-effort root, emulator and tampering checks. None of these are tamper-proof. */
final class SecurityCheck {
    // SHA-256 of the release signing certificate (public value, not a secret).
    private static final String CERT_SHA256 =
            "0DFD4BF23A7E06B7436004175313581D623680A430A86064167968197BE3ADBD";

    private SecurityCheck() {}

    static String status(Context context) {
        boolean rooted = isRooted();
        boolean emulator = isEmulator();
        boolean debuggable = (context.getApplicationInfo().flags & ApplicationInfo.FLAG_DEBUGGABLE) != 0;
        boolean tampered = !signatureMatches(context);
        return "{\\"rooted\\":" + rooted + ",\\"emulator\\":" + emulator
                + ",\\"debuggable\\":" + debuggable + ",\\"tampered\\":" + tampered + "}";
    }

    private static boolean isRooted() {
        String[] paths = {"/system/bin/su", "/system/xbin/su", "/sbin/su", "/system/su",
                "/su/bin/su", "/data/local/xbin/su", "/data/local/bin/su",
                "/system/app/Superuser.apk", "/system/app/SuperSU.apk", "/data/adb/magisk"};
        for (String path : paths) {
            if (new File(path).exists()) return true;
        }
        String tags = Build.TAGS;
        return tags != null && tags.contains("test-keys");
    }

    private static boolean isEmulator() {
        return Build.FINGERPRINT.startsWith("generic")
                || Build.FINGERPRINT.contains("emulator")
                || Build.MODEL.contains("Emulator")
                || Build.MODEL.contains("Android SDK built for")
                || Build.MANUFACTURER.contains("Genymotion")
                || Build.HARDWARE.contains("goldfish")
                || Build.HARDWARE.contains("ranchu")
                || Build.PRODUCT.contains("sdk_gphone");
    }

    @SuppressWarnings("deprecation")
    private static boolean signatureMatches(Context context) {
        try {
            PackageManager pm = context.getPackageManager();
            Signature[] signatures;
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                PackageInfo info = pm.getPackageInfo(context.getPackageName(), PackageManager.GET_SIGNING_CERTIFICATES);
                signatures = info.signingInfo.getApkContentsSigners();
            } else {
                PackageInfo info = pm.getPackageInfo(context.getPackageName(), PackageManager.GET_SIGNATURES);
                signatures = info.signatures;
            }
            for (Signature signature : signatures) {
                byte[] digest = MessageDigest.getInstance("SHA-256").digest(signature.toByteArray());
                StringBuilder hex = new StringBuilder();
                for (byte b : digest) hex.append(String.format("%02X", b));
                if (hex.toString().equals(CERT_SHA256)) return true;
            }
            return false;
        } catch (Exception e) {
            return false;
        }
    }
}
