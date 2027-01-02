package com.yannmalen546wq.malenapp;

import android.app.Activity;
import android.app.AlertDialog;
import android.webkit.JsResult;
import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.webkit.CookieManager;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;

import java.io.IOException;
import java.io.OutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.charset.StandardCharsets;

public final class MainActivity extends Activity {
    private static final int CREATE_BACKUP_REQUEST = 1;
    private static final int PICK_BACKUP_REQUEST = 2;
    private static final int PICK_CONTACT_REQUEST = 3;
    private static final int DRIVE_AUTH_REQUEST = 4;
    private static final int DRIVE_ACCOUNT_REQUEST = 5;
    private static final String APP_URL = "https://yannmalen546-wq.github.io/Malen-App-/";
    private static final String APP_HOST = "yannmalen546-wq.github.io";

    private WebView webView;
    private ValueCallback<Uri[]> fileChooserCallback;
    private String pendingBackup;
    private String pendingImport;
    private boolean pageLoaded;
    private LocalDatabase localDatabase;

    private static boolean shouldLoadInWebView(Uri uri) {
        if (!"https".equals(uri.getScheme())) return false;
        String host = uri.getHost();
        if (APP_HOST.equals(host)) return true;
        return false;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            getWindow().setDecorFitsSystemWindows(true);
        }

        webView = new WebView(this);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setDomStorageEnabled(true);
        webView.getSettings().setAllowFileAccess(false);
        webView.getSettings().setAllowContentAccess(true);
        webView.getSettings().setSupportMultipleWindows(false);
        CookieManager cookieManager = CookieManager.getInstance();
        cookieManager.setAcceptCookie(true);
        cookieManager.setAcceptThirdPartyCookies(webView, true);
        webView.addJavascriptInterface(new BackupBridge(), "AndroidBackup");
        localDatabase = new LocalDatabase(this);
        webView.addJavascriptInterface(localDatabase, "AndroidDB");
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public void onPageFinished(WebView view, String url) {
                pageLoaded = true;
                deliverPendingImport();
            }

            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                Uri uri = request.getUrl();
                if (shouldLoadInWebView(uri)) {
                    return false;
                }
                try {
                    startActivity(new Intent(Intent.ACTION_VIEW, uri));
                } catch (ActivityNotFoundException e) {
                    Toast.makeText(MainActivity.this, "មិនអាចបើកតំណនេះបានទេ", Toast.LENGTH_LONG).show();
                }
                return true;
            }
        });
        webView.setWebChromeClient(new WebChromeClient() {
            // WebView auto-cancels confirm() unless handled, which silently broke delete actions.
            @Override
            public boolean onJsConfirm(WebView view, String url, String message, JsResult result) {
                new AlertDialog.Builder(MainActivity.this)
                        .setMessage(message)
                        .setPositiveButton(android.R.string.ok, (d, w) -> result.confirm())
                        .setNegativeButton(android.R.string.cancel, (d, w) -> result.cancel())
                        .setOnCancelListener(d -> result.cancel())
                        .show();
                return true;
            }

            @Override
            public boolean onJsAlert(WebView view, String url, String message, JsResult result) {
                new AlertDialog.Builder(MainActivity.this)
                        .setMessage(message)
                        .setPositiveButton(android.R.string.ok, (d, w) -> result.confirm())
                        .setOnCancelListener(d -> result.confirm())
                        .show();
                return true;
            }

            @Override
            public boolean onShowFileChooser(
                    WebView view,
                    ValueCallback<Uri[]> filePathCallback,
                    FileChooserParams fileChooserParams) {
                if (fileChooserCallback != null) {
                    fileChooserCallback.onReceiveValue(null);
                }
                fileChooserCallback = filePathCallback;
                Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
                intent.addCategory(Intent.CATEGORY_OPENABLE);
                intent.setType("application/json");
                try {
                    startActivityForResult(intent, PICK_BACKUP_REQUEST);
                    return true;
                } catch (ActivityNotFoundException e) {
                    fileChooserCallback = null;
                    filePathCallback.onReceiveValue(null);
                    Toast.makeText(MainActivity.this, "មិនអាចបើកកម្មវិធីជ្រើសឯកសារបានទេ", Toast.LENGTH_LONG).show();
                    return false;
                }
            }
        });

        setContentView(webView);
        webView.loadUrl(APP_URL);
        autoBackup();
        handleIncomingIntent(getIntent());
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        handleIncomingIntent(intent);
    }

    private void handleIncomingIntent(Intent intent) {
        if (intent == null) return;
        String action = intent.getAction();
        Uri uri = null;
        if (Intent.ACTION_SEND.equals(action)) {
            uri = intent.getParcelableExtra(Intent.EXTRA_STREAM);
        } else if (Intent.ACTION_VIEW.equals(action)) {
            uri = intent.getData();
        }
        if (uri == null) return;
        try (java.io.InputStream in = getContentResolver().openInputStream(uri)) {
            if (in == null) return;
            java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream();
            byte[] buf = new byte[8192];
            int n;
            while ((n = in.read(buf)) > 0) {
                out.write(buf, 0, n);
                if (out.size() > 20 * 1024 * 1024) throw new IOException("File too large");
            }
            pendingImport = new String(out.toByteArray(), StandardCharsets.UTF_8);
            deliverPendingImport();
        } catch (IOException | SecurityException e) {
            Toast.makeText(this, "មិនអាចអានឯកសារបានទេ: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    private void deliverPendingImport() {
        if (!pageLoaded || pendingImport == null || webView == null) return;
        String text = pendingImport;
        pendingImport = null;
        webView.evaluateJavascript("window.importSharedBackup && window.importSharedBackup("
                + org.json.JSONObject.quote(text) + ")", null);
    }

    @Override
    protected void onStop() {
        super.onStop();
        autoBackup();
    }

    /** Writes the latest records to Downloads/MalenApp/malen-auto-backup.json on open and close. */
    private void autoBackup() {
        final LocalDatabase db = localDatabase;
        if (db == null) return;
        new Thread(() -> {
            try {
                String json = db.getRecords();
                if ("[]".equals(json)) return; // never overwrite a good backup with an empty one
                writeAutoBackup(json);
            } catch (Exception ignored) {
            }
        }).start();
    }

    private void writeAutoBackup(String json) throws IOException {
        final String name = "malen-auto-backup.json";
        byte[] bytes = json.getBytes(StandardCharsets.UTF_8);
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.Q) {
            File dir = getExternalFilesDir(null);
            if (dir == null) return;
            try (FileOutputStream out = new FileOutputStream(new File(dir, name))) {
                out.write(bytes);
            }
            return;
        }
        ContentResolver resolver = getContentResolver();
        Uri collection = MediaStore.Downloads.EXTERNAL_CONTENT_URI;
        Uri target = null;
        try (Cursor c = resolver.query(collection, new String[]{MediaStore.Downloads._ID},
                MediaStore.Downloads.DISPLAY_NAME + "=? AND " + MediaStore.Downloads.RELATIVE_PATH + " LIKE ?",
                new String[]{name, Environment.DIRECTORY_DOWNLOADS + "/MalenApp%"}, null)) {
            if (c != null && c.moveToFirst()) {
                target = Uri.withAppendedPath(collection, String.valueOf(c.getLong(0)));
            }
        }
        if (target == null) {
            ContentValues values = new ContentValues();
            values.put(MediaStore.Downloads.DISPLAY_NAME, name);
            values.put(MediaStore.Downloads.MIME_TYPE, "application/json");
            values.put(MediaStore.Downloads.RELATIVE_PATH, Environment.DIRECTORY_DOWNLOADS + "/MalenApp");
            target = resolver.insert(collection, values);
        }
        if (target == null) return;
        try (OutputStream out = resolver.openOutputStream(target, "wt")) {
            if (out != null) out.write(bytes);
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_BACKUP_REQUEST) {
            if (fileChooserCallback != null) {
                Uri[] result = resultCode == RESULT_OK && data != null && data.getData() != null
                        ? new Uri[]{data.getData()}
                        : null;
                fileChooserCallback.onReceiveValue(result);
                fileChooserCallback = null;
            }
            return;
        }
        if (requestCode == DRIVE_ACCOUNT_REQUEST) {
            String name = resultCode == RESULT_OK && data != null
                    ? data.getStringExtra(android.accounts.AccountManager.KEY_ACCOUNT_NAME) : null;
            if (name == null) { deliverDriveToken(null, "cancelled"); return; }
            authorizeDrive(new android.accounts.Account(name, "com.google"));
            return;
        }
        if (requestCode == DRIVE_AUTH_REQUEST) {
            try {
                com.google.android.gms.auth.api.identity.AuthorizationResult result =
                        com.google.android.gms.auth.api.identity.Identity.getAuthorizationClient(this)
                                .getAuthorizationResultFromIntent(data);
                deliverDriveToken(result.getAccessToken(), null);
            } catch (Exception e) {
                deliverDriveToken(null, "resultCode=" + resultCode + " " + e.getClass().getSimpleName() + ": " + e.getMessage());
            }
            return;
        }
        if (requestCode == PICK_CONTACT_REQUEST) {
            if (resultCode == RESULT_OK && data != null && data.getData() != null) {
                deliverContact(data.getData());
            }
            return;
        }
        if (requestCode == CREATE_BACKUP_REQUEST) {
            if (resultCode == RESULT_OK && data != null && data.getData() != null) {
                writeBackup(data.getData());
            } else {
                pendingBackup = null;
            }
        }
    }

    // Native Google authorization: Google blocks OAuth inside WebViews.
    private void requestDriveToken(boolean chooseAccount) {
        if (!chooseAccount) { authorizeDrive(null); return; }
        Intent picker = com.google.android.gms.common.AccountPicker.newChooseAccountIntent(
                new com.google.android.gms.common.AccountPicker.AccountChooserOptions.Builder()
                        .setAllowableAccountsTypes(java.util.Collections.singletonList("com.google"))
                        .build());
        startActivityForResult(picker, DRIVE_ACCOUNT_REQUEST);
    }

    private void authorizeDrive(android.accounts.Account account) {
        com.google.android.gms.auth.api.identity.AuthorizationRequest.Builder builder =
                com.google.android.gms.auth.api.identity.AuthorizationRequest.builder()
                        .setRequestedScopes(java.util.Collections.singletonList(
                                new com.google.android.gms.common.api.Scope("https://www.googleapis.com/auth/drive.appdata")));
        if (account != null) builder.setAccount(account);
        com.google.android.gms.auth.api.identity.AuthorizationRequest request = builder.build();
        com.google.android.gms.auth.api.identity.Identity.getAuthorizationClient(this)
                .authorize(request)
                .addOnSuccessListener(result -> {
                    if (result.hasResolution() && result.getPendingIntent() != null) {
                        try {
                            startIntentSenderForResult(result.getPendingIntent().getIntentSender(),
                                    DRIVE_AUTH_REQUEST, null, 0, 0, 0);
                        } catch (android.content.IntentSender.SendIntentException e) {
                            deliverDriveToken(null, "resolution");
                        }
                    } else {
                        deliverDriveToken(result.getAccessToken(), null);
                    }
                })
                .addOnFailureListener(e -> deliverDriveToken(null, String.valueOf(e.getMessage())));
    }

    private void deliverDriveToken(String token, String error) {
        if (webView == null) return;
        webView.evaluateJavascript("window.onDriveToken && window.onDriveToken("
                + org.json.JSONObject.quote(token == null ? "" : token) + ","
                + org.json.JSONObject.quote(error == null ? "" : error) + ")", null);
    }

    private void deliverContact(Uri uri) {
        String[] columns = {
                android.provider.ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME,
                android.provider.ContactsContract.CommonDataKinds.Phone.NUMBER
        };
        try (Cursor c = getContentResolver().query(uri, columns, null, null, null)) {
            if (c != null && c.moveToFirst() && webView != null) {
                String name = c.getString(0) == null ? "" : c.getString(0);
                String number = c.getString(1) == null ? "" : c.getString(1);
                webView.evaluateJavascript("window.onContactPicked && window.onContactPicked("
                        + org.json.JSONObject.quote(name) + "," + org.json.JSONObject.quote(number) + ")", null);
            }
        } catch (SecurityException e) {
            Toast.makeText(this, "មិនអាចអានលេខទូរស័ព្ទបានទេ", Toast.LENGTH_LONG).show();
        }
    }

    private void writeBackup(Uri destination) {
        try (OutputStream output = getContentResolver().openOutputStream(destination)) {
            if (output == null || pendingBackup == null) {
                throw new IOException("Unable to open backup destination");
            }
            output.write(pendingBackup.getBytes(StandardCharsets.UTF_8));
            Toast.makeText(this, "បានរក្សាទុកឯកសារ Backup", Toast.LENGTH_LONG).show();
        } catch (IOException e) {
            Toast.makeText(this, "បរាជ័យក្នុងការរក្សាទុក Backup: " + e.getMessage(), Toast.LENGTH_LONG).show();
        } finally {
            pendingBackup = null;
        }
    }

    @Override
    public void onBackPressed() {
        if (webView != null && webView.canGoBack()) {
            webView.goBack();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    protected void onDestroy() {
        if (fileChooserCallback != null) {
            fileChooserCallback.onReceiveValue(null);
            fileChooserCallback = null;
        }
        if (webView != null) {
            webView.destroy();
            webView = null;
        }
        if (localDatabase != null) {
            localDatabase.close();
        }
        super.onDestroy();
    }

    private final class BackupBridge {
        @JavascriptInterface
        public void saveBackup(String filename, String contents) {
            saveFile(filename, contents, "application/json");
        }

        @JavascriptInterface
        public String appVersion() {
            try {
                return getPackageManager().getPackageInfo(getPackageName(), 0).versionName;
            } catch (Exception e) {
                return "";
            }
        }

        @JavascriptInterface
        public void openExternal(String url) {
            if (url == null || !url.startsWith("https://github.com/yannmalen546-wq/")) return;
            runOnUiThread(() -> {
                try {
                    startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
                } catch (ActivityNotFoundException ignored) { }
            });
        }

        @JavascriptInterface
        public String securityStatus() {
            return SecurityCheck.status(MainActivity.this);
        }

        @JavascriptInterface
        public void requestDriveToken() {
            runOnUiThread(() -> MainActivity.this.requestDriveToken(false));
        }

        @JavascriptInterface
        public void requestDriveTokenWithPicker() {
            runOnUiThread(() -> MainActivity.this.requestDriveToken(true));
        }

        @JavascriptInterface
        public void pickContact() {
            runOnUiThread(() -> {
                Intent intent = new Intent(Intent.ACTION_PICK,
                        android.provider.ContactsContract.CommonDataKinds.Phone.CONTENT_URI);
                try {
                    startActivityForResult(intent, PICK_CONTACT_REQUEST);
                } catch (ActivityNotFoundException e) {
                    Toast.makeText(MainActivity.this, "មិនអាចបើក Contacts បានទេ", Toast.LENGTH_LONG).show();
                }
            });
        }

        @JavascriptInterface
        public void printReport(String html) {
            runOnUiThread(() -> {
                WebView printView = new WebView(MainActivity.this);
                printView.setWebViewClient(new WebViewClient() {
                    @Override
                    public void onPageFinished(WebView view, String url) {
                        android.print.PrintManager pm = (android.print.PrintManager) getSystemService(PRINT_SERVICE);
                        pm.print("Malen-Report", view.createPrintDocumentAdapter("Malen-Report"),
                                new android.print.PrintAttributes.Builder().build());
                    }
                });
                printView.loadDataWithBaseURL(null, html, "text/html", "UTF-8", null);
            });
        }

        @JavascriptInterface
        public void saveFile(String filename, String contents, String mime) {
            runOnUiThread(() -> {
                pendingBackup = contents;
                Intent intent = new Intent(Intent.ACTION_CREATE_DOCUMENT);
                intent.addCategory(Intent.CATEGORY_OPENABLE);
                intent.setType(mime);
                intent.putExtra(Intent.EXTRA_TITLE, filename);
                try {
                    startActivityForResult(intent, CREATE_BACKUP_REQUEST);
                } catch (ActivityNotFoundException e) {
                    pendingBackup = null;
                    Toast.makeText(MainActivity.this, "មិនអាចបើកកម្មវិធីរក្សាទុកឯកសារបានទេ", Toast.LENGTH_LONG).show();
                }
            });
        }

        @JavascriptInterface
        public void shareBackup(String filename, String contents) {
            runOnUiThread(() -> {
                try {
                    File shareDirectory = new File(getCacheDir(), "shared-backups");
                    if (!shareDirectory.exists() && !shareDirectory.mkdirs()) {
                        throw new IOException("Unable to create temporary backup folder");
                    }
                    String safeFilename = filename.replaceAll("[^A-Za-z0-9._-]", "_");
                    File backup = new File(shareDirectory, safeFilename);
                    try (FileOutputStream output = new FileOutputStream(backup)) {
                        output.write(contents.getBytes(StandardCharsets.UTF_8));
                    }

                    Uri uri = new Uri.Builder()
                            .scheme("content")
                            .authority(getPackageName() + ".backup-share")
                            .appendPath("backup")
                            .appendPath(safeFilename)
                            .build();
                    Intent shareIntent = new Intent(Intent.ACTION_SEND);
                    shareIntent.setType("application/json");
                    shareIntent.putExtra(Intent.EXTRA_STREAM, uri);
                    shareIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                    shareIntent.setClipData(ClipData.newUri(getContentResolver(), safeFilename, uri));
                    startActivity(Intent.createChooser(shareIntent, "Share app data"));
                } catch (IOException | ActivityNotFoundException e) {
                    Toast.makeText(MainActivity.this, "បរាជ័យក្នុងការចែករំលែក: " + e.getMessage(), Toast.LENGTH_LONG).show();
                }
            });
        }
    }
}
