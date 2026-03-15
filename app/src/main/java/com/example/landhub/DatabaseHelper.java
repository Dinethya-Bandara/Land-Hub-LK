package com.example.landhub;

import android.content.Context;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "landhub.db";
    private static final int DB_VERSION = 2;

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        // ================= USERS =================
        db.execSQL(
                "CREATE TABLE users (" +
                        "user_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "full_name TEXT NOT NULL," +
                        "email TEXT UNIQUE NOT NULL," +
                        "mobile TEXT UNIQUE NOT NULL," +
                        "password TEXT NOT NULL," +
                        "created_at TEXT DEFAULT CURRENT_TIMESTAMP)"
        );

        // ================= LAND ADS =================
        db.execSQL(
                "CREATE TABLE land_ads (" +
                        "ad_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "user_id INTEGER NOT NULL," +
                        "title TEXT NOT NULL," +
                        "description TEXT," +
                        "price REAL NOT NULL," +
                        "land_size TEXT," +
                        "category TEXT DEFAULT 'Land'," +
                        "city TEXT," +
                        "district TEXT," +
                        "address TEXT," +
                        "image_path TEXT," +
                        "seller_name TEXT," +
                        "seller_phone TEXT," +
                        "latitude REAL," +
                        "longitude REAL," +
                        "status TEXT DEFAULT 'ACTIVE'," +
                        "created_at TEXT DEFAULT CURRENT_TIMESTAMP," +
                        "FOREIGN KEY(user_id) REFERENCES users(user_id))"
        );

        // ================= IMAGES =================
        db.execSQL(
                "CREATE TABLE land_images (" +
                        "image_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "ad_id INTEGER NOT NULL," +
                        "image_path TEXT NOT NULL," +
                        "FOREIGN KEY(ad_id) REFERENCES land_ads(ad_id))"
        );

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS otp_codes");
        db.execSQL("DROP TABLE IF EXISTS settings");
        db.execSQL("DROP TABLE IF EXISTS bluetooth_properties");
        db.execSQL("DROP TABLE IF EXISTS land_images");
        db.execSQL("DROP TABLE IF EXISTS land_ads");
        db.execSQL("DROP TABLE IF EXISTS users");
        onCreate(db);
    }

    // ================= REGISTRATION =================

    // Check if email or mobile already exists
    public boolean userExists(String email, String mobile) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT user_id FROM users WHERE email=? OR mobile=?",
                new String[]{email, mobile}
        );
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    // Insert new user
    public boolean insertUser(String name, String email, String mobile, String password) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("full_name", name);
        values.put("email", email);
        values.put("mobile", mobile);
        values.put("password", password);

        long result = db.insert("users", null, values);
        return result != -1;
    }

    // ================= LOGIN =================

    public boolean checkUser(String mobile, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT user_id FROM users WHERE mobile=? AND password=?",
                new String[]{mobile, password}
        );
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    // ================= CHANGE PASSWORD =================

    // ✔ Check current password
    public boolean checkCurrentPassword(int userId, String currentPassword) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT user_id FROM users WHERE user_id=? AND password=?",
                new String[]{String.valueOf(userId), currentPassword}
        );
        boolean valid = cursor.getCount() > 0;
        cursor.close();
        return valid;
    }

    // ✔ Update password
    public boolean updateUserPassword(int userId, String newPassword) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("password", newPassword);

        int rows = db.update(
                "users",
                values,
                "user_id=?",
                new String[]{String.valueOf(userId)}
        );

        return rows > 0;
    }

    // ================= OTP =================

    public void saveOtp(int userId, String otp) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete("otp_codes", "user_id=?", new String[]{String.valueOf(userId)});

        ContentValues cv = new ContentValues();
        cv.put("user_id", userId);
        cv.put("otp", otp);
        db.insert("otp_codes", null, cv);
    }

    public boolean verifyOtp(int userId, String otp) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT otp_id FROM otp_codes WHERE user_id=? AND otp=?",
                new String[]{String.valueOf(userId), otp}
        );
        boolean valid = cursor.getCount() > 0;
        cursor.close();
        return valid;
    }

    public void clearOtp(int userId) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete("otp_codes", "user_id=?", new String[]{String.valueOf(userId)});
    }

    // ================= LAND ADS =================

    public boolean insertLandAd(int userId, String title, String description,
                                double price, String landSize, String district,
                                String address, double latitude, double longitude) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues cv = new ContentValues();
        cv.put("user_id", userId);
        cv.put("title", title);
        cv.put("description", description);
        cv.put("price", price);
        cv.put("land_size", landSize);
        cv.put("district", district);
        cv.put("address", address);
        cv.put("latitude", latitude);
        cv.put("longitude", longitude);

        return db.insert("land_ads", null, cv) != -1;
    }
}
