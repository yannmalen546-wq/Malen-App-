package com.yannmalen546wq.malenapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.webkit.JavascriptInterface;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashSet;
import java.util.Set;

/** On-device SQLite storage for customer/work records, exposed to the WebView. */
final class LocalDatabase extends SQLiteOpenHelper {
    private static final String NAME = "malen.db";
    private static final int VERSION = 1;

    LocalDatabase(Context context) {
        super(context, NAME, null, VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE records (id TEXT PRIMARY KEY, position INTEGER NOT NULL, data TEXT NOT NULL)");
        db.execSQL("CREATE TABLE meta (key TEXT PRIMARY KEY, value TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
    }

    @JavascriptInterface
    public boolean isInitialized() {
        try (Cursor c = getReadableDatabase().rawQuery("SELECT 1 FROM meta WHERE key = 'initialized'", null)) {
            return c.moveToFirst();
        }
    }

    @JavascriptInterface
    public String getRecords() {
        JSONArray array = new JSONArray();
        try (Cursor c = getReadableDatabase().rawQuery("SELECT data FROM records ORDER BY position", null)) {
            while (c.moveToNext()) {
                try {
                    array.put(new JSONObject(c.getString(0)));
                } catch (JSONException ignored) {
                }
            }
        }
        return array.toString();
    }

    @JavascriptInterface
    public boolean saveRecords(String json) {
        SQLiteDatabase db = getWritableDatabase();
        db.beginTransaction();
        try {
            JSONArray array = new JSONArray(json);
            db.delete("records", null, null);
            Set<String> usedIds = new HashSet<>();
            for (int i = 0; i < array.length(); i++) {
                JSONObject record = array.getJSONObject(i);
                ContentValues values = new ContentValues();
                String id = record.optString("id", String.valueOf(i));
                // Duplicate ids must not overwrite each other and silently lose records.
                if (!usedIds.add(id)) {
                    id = id + "#" + i;
                    usedIds.add(id);
                }
                values.put("id", id);
                values.put("position", i);
                values.put("data", record.toString());
                db.insertWithOnConflict("records", null, values, SQLiteDatabase.CONFLICT_REPLACE);
            }
            ContentValues meta = new ContentValues();
            meta.put("key", "initialized");
            meta.put("value", "1");
            db.insertWithOnConflict("meta", null, meta, SQLiteDatabase.CONFLICT_REPLACE);
            db.setTransactionSuccessful();
            return true;
        } catch (JSONException | SQLiteException e) {
            return false;
        } finally {
            db.endTransaction();
        }
    }
}
