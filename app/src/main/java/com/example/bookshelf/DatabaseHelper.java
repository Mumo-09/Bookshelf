
package com.example.bookshelf;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "library.db";
    private static final int DATABASE_VERSION = 1;

    public static final String TABLE_BOOKS = "books";

    public static final String COL_ID = "id";
    public static final String COL_TITLE = "title";
    public static final String COL_AUTHOR = "author";
    public static final String COL_YEAR = "year_published";
    public static final String COL_AVAILABLE = "available";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        String createTable = "CREATE TABLE " + TABLE_BOOKS + " ("
                + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_TITLE + " TEXT NOT NULL, "
                + COL_AUTHOR + " TEXT NOT NULL, "
                + COL_YEAR + " INTEGER NOT NULL, "
                + COL_AVAILABLE + " INTEGER NOT NULL"
                + ")";

        db.execSQL(createTable);

        // Insert five sample books for database inspection.
        insertSample(db, "Introduction to Java",
                "John Smith", 2020, 1);

        insertSample(db, "Android Development",
                "Mary Jones", 2022, 1);

        insertSample(db, "Database Systems",
                "Thomas Brown", 2019, 0);

        insertSample(db, "Computer Networks",
                "David Wilson", 2021, 1);

        insertSample(db, "Software Engineering",
                "Sarah White", 2023, 1);
    }

    private void insertSample(SQLiteDatabase db,
                              String title,
                              String author,
                              int year,
                              int available) {

        ContentValues values = new ContentValues();

        values.put(COL_TITLE, title);
        values.put(COL_AUTHOR, author);
        values.put(COL_YEAR, year);
        values.put(COL_AVAILABLE, available);

        db.insert(TABLE_BOOKS, null, values);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db,
                          int oldVersion,
                          int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_BOOKS);
        onCreate(db);
    }

    // ADD BOOK
    public long addBook(String title,
                        String author,
                        int year,
                        boolean available) {

        SQLiteDatabase db = getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put(COL_TITLE, title);
        values.put(COL_AUTHOR, author);
        values.put(COL_YEAR, year);
        values.put(COL_AVAILABLE, available ? 1 : 0);

        return db.insert(TABLE_BOOKS, null, values);
    }

    // UPDATE BOOK
    public int updateBook(int id,
                          String title,
                          String author,
                          int year,
                          boolean available) {

        SQLiteDatabase db = getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put(COL_TITLE, title);
        values.put(COL_AUTHOR, author);
        values.put(COL_YEAR, year);
        values.put(COL_AVAILABLE, available ? 1 : 0);

        return db.update(
                TABLE_BOOKS,
                values,
                COL_ID + "=?",
                new String[]{String.valueOf(id)}
        );
    }

    // DELETE BOOK
    public int deleteBook(int id) {

        SQLiteDatabase db = getWritableDatabase();

        return db.delete(
                TABLE_BOOKS,
                COL_ID + "=?",
                new String[]{String.valueOf(id)}
        );
    }

    // SEARCH AND DISPLAY BOOKS
    public ArrayList<Book> getBooks(String searchText) {

        ArrayList<Book> books = new ArrayList<>();

        SQLiteDatabase db = getReadableDatabase();

        Cursor cursor = db.query(
                TABLE_BOOKS,
                null,
                COL_TITLE + " LIKE ?",
                new String[]{"%" + searchText + "%"},
                null,
                null,
                COL_TITLE + " ASC"
        );

        try {
            while (cursor.moveToNext()) {

                int id = cursor.getInt(
                        cursor.getColumnIndexOrThrow(COL_ID));

                String title = cursor.getString(
                        cursor.getColumnIndexOrThrow(COL_TITLE));

                String author = cursor.getString(
                        cursor.getColumnIndexOrThrow(COL_AUTHOR));

                int year = cursor.getInt(
                        cursor.getColumnIndexOrThrow(COL_YEAR));

                int available = cursor.getInt(
                        cursor.getColumnIndexOrThrow(COL_AVAILABLE));

                Book book = new Book(
                        id, title, author, year, available == 1);

                books.add(book);
            }
        } finally {
            cursor.close();
        }

        return books;
    }

    // TOTAL BOOK COUNT
    public int getBookCount() {

        SQLiteDatabase db = getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT COUNT(*) FROM " + TABLE_BOOKS,
                null
        );

        int count = 0;

        try {
            if (cursor.moveToFirst()) {
                count = cursor.getInt(0);
            }
        } finally {
            cursor.close();
        }

        return count;
    }

    // BOOK MODEL
    public static class Book {

        public int id;
        public String title;
        public String author;
        public int year;
        public boolean available;

        public Book(int id,
                    String title,
                    String author,
                    int year,
                    boolean available) {

            this.id = id;
            this.title = title;
            this.author = author;
            this.year = year;
            this.available = available;
        }
    }
}
