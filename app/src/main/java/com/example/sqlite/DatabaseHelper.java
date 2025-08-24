package com.example.sqlite;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "contactDB";
    private static final int DATABASE_VERSION = 1;
    private static final String TABLE_SUBMISSIONS = "submissions";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_TABLE = "CREATE TABLE " + TABLE_SUBMISSIONS + "("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "name TEXT,"
                + "email TEXT,"
                + "phone TEXT,"
                + "subject TEXT,"
                + "message TEXT)";
        db.execSQL(CREATE_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SUBMISSIONS);
        onCreate(db);
    }

    // Insert submission
    public long insertSubmission(String name, String email, String phone, String subject, String message) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name", name);
        values.put("email", email);
        values.put("phone", phone);
        values.put("subject", subject);
        values.put("message", message);
        return db.insert(TABLE_SUBMISSIONS, null, values);
    }

    // Delete single submission by ID
    public boolean deleteSubmission(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rows = db.delete(TABLE_SUBMISSIONS, "id=?", new String[]{String.valueOf(id)});
        return rows > 0;
    }

    // Delete all submissions
    public void deleteAllSubmissions() {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_SUBMISSIONS, null, null);
    }

    // Get all submissions as a List<Submission>
    public List<Submission> getAllSubmissionsList() {
        List<Submission> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_SUBMISSIONS + " ORDER BY id DESC", null);
        if (cursor.moveToFirst()) {
            do {
                list.add(new Submission(
                        cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                        cursor.getString(cursor.getColumnIndexOrThrow("name")),
                        cursor.getString(cursor.getColumnIndexOrThrow("email")),
                        cursor.getString(cursor.getColumnIndexOrThrow("phone")),
                        cursor.getString(cursor.getColumnIndexOrThrow("subject")),
                        cursor.getString(cursor.getColumnIndexOrThrow("message"))
                ));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }
}
