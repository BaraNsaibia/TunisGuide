package com.tunisguide.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.HashSet;
import java.util.Set;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "tunisguide.db";
    private static final int DATABASE_VERSION = 2;

    public static final String TABLE_FAVORITES = "favorites";
    public static final String COLUMN_ID = "destination_id";
    public static final String COLUMN_TIMESTAMP = "added_timestamp";

    public static final String TABLE_RATINGS = "ratings";
    public static final String COLUMN_RATING_DEST_ID = "destination_id";
    public static final String COLUMN_RATING_VALUE = "rating";
    public static final String COLUMN_RATING_TIMESTAMP = "timestamp";

    private static DatabaseHelper instance;

    public static synchronized DatabaseHelper getInstance(Context context) {
        if (instance == null) {
            instance = new DatabaseHelper(context.getApplicationContext());
        }
        return instance;
    }

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createFavoritesTable = "CREATE TABLE IF NOT EXISTS " + TABLE_FAVORITES + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY, " +
                COLUMN_TIMESTAMP + " INTEGER NOT NULL)";
        db.execSQL(createFavoritesTable);

        String createRatingsTable = "CREATE TABLE IF NOT EXISTS " + TABLE_RATINGS + " (" +
                COLUMN_RATING_DEST_ID + " INTEGER PRIMARY KEY, " +
                COLUMN_RATING_VALUE + " REAL NOT NULL, " +
                COLUMN_RATING_TIMESTAMP + " INTEGER NOT NULL)";
        db.execSQL(createRatingsTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if (oldVersion < 2) {
            String createRatingsTable = "CREATE TABLE IF NOT EXISTS " + TABLE_RATINGS + " (" +
                    COLUMN_RATING_DEST_ID + " INTEGER PRIMARY KEY, " +
                    COLUMN_RATING_VALUE + " REAL NOT NULL, " +
                    COLUMN_RATING_TIMESTAMP + " INTEGER NOT NULL)";
            db.execSQL(createRatingsTable);
        }
    }

    public boolean addFavorite(int destinationId) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_ID, destinationId);
        values.put(COLUMN_TIMESTAMP, System.currentTimeMillis());
        long result = db.insertWithOnConflict(TABLE_FAVORITES, null, values, SQLiteDatabase.CONFLICT_REPLACE);
        return result != -1;
    }

    public boolean removeFavorite(int destinationId) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rows = db.delete(TABLE_FAVORITES, COLUMN_ID + " = ?", new String[]{String.valueOf(destinationId)});
        return rows > 0;
    }

    public boolean isFavorite(int destinationId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_FAVORITES, new String[]{COLUMN_ID},
                COLUMN_ID + " = ?", new String[]{String.valueOf(destinationId)},
                null, null, null);
        boolean exists = (cursor != null && cursor.getCount() > 0);
        if (cursor != null) {
            cursor.close();
        }
        return exists;
    }

    public Set<Integer> getFavoriteIds() {
        Set<Integer> set = new HashSet<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_FAVORITES, new String[]{COLUMN_ID},
                null, null, null, null, COLUMN_TIMESTAMP + " DESC");
        if (cursor != null) {
            while (cursor.moveToNext()) {
                set.add(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)));
            }
            cursor.close();
        }
        return set;
    }

    public int getFavoriteCount() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + TABLE_FAVORITES, null);
        int count = 0;
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                count = cursor.getInt(0);
            }
            cursor.close();
        }
        return count;
    }

    public boolean saveRating(int destinationId, float rating) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_RATING_DEST_ID, destinationId);
        values.put(COLUMN_RATING_VALUE, rating);
        values.put(COLUMN_RATING_TIMESTAMP, System.currentTimeMillis());
        long result = db.insertWithOnConflict(TABLE_RATINGS, null, values, SQLiteDatabase.CONFLICT_REPLACE);
        return result != -1;
    }

    public float getRating(int destinationId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_RATINGS, new String[]{COLUMN_RATING_VALUE},
                COLUMN_RATING_DEST_ID + " = ?", new String[]{String.valueOf(destinationId)},
                null, null, null);
        float rating = 0f;
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                rating = cursor.getFloat(0);
            }
            cursor.close();
        }
        return rating;
    }

    public boolean hasRated(int destinationId) {
        return getRating(destinationId) > 0f;
    }

    public boolean removeRating(int destinationId) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rows = db.delete(TABLE_RATINGS, COLUMN_RATING_DEST_ID + " = ?", new String[]{String.valueOf(destinationId)});
        return rows > 0;
    }

    public int getRatedCount() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + TABLE_RATINGS, null);
        int count = 0;
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                count = cursor.getInt(0);
            }
            cursor.close();
        }
        return count;
    }
}
