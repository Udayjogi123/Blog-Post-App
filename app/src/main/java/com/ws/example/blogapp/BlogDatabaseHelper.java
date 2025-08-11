package com.ws.example.blogapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.*;

import java.util.ArrayList;

public class BlogDatabaseHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "blog_db";
    private static final int DB_VERSION = 1;

    private static final String TABLE_NAME = "blogs";
    private static final String COL_ID = "id";
    private static final String COL_TITLE = "title";
    private static final String COL_CONTENT = "content";
    private static final String COL_DESCRIPTION = "description";

    public BlogDatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String query = "CREATE TABLE " + TABLE_NAME + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_TITLE + " TEXT, " +
                COL_CONTENT + " TEXT, " +
                COL_DESCRIPTION + " TEXT)";
        db.execSQL(query);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    // Insert blog
    public boolean insertBlog(String title, String content, String description) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_TITLE, title);
        values.put(COL_CONTENT, content);
        values.put(COL_DESCRIPTION, description);
        long result = db.insert(TABLE_NAME, null, values);
        return result != -1;
    }

    // Fetch all blogs
    public ArrayList<String> getAllBlogs() {
        ArrayList<String> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_NAME, null);
        if (cursor.moveToFirst()) {
            do {
                String title = cursor.getString(cursor.getColumnIndexOrThrow(COL_TITLE));
                String content = cursor.getString(cursor.getColumnIndexOrThrow(COL_CONTENT));
                String description = cursor.getString(cursor.getColumnIndexOrThrow(COL_DESCRIPTION));
                list.add("Title: " + title + "\nContent: " + content + "\nDescription: " + description);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }
}
