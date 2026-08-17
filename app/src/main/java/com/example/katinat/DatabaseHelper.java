package com.example.katinat;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "UserDB.db";
    private static final int DATABASE_VERSION = 1;
    private static final String TABLE_NAME = "users";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_PHONE = "phone";
    private static final String COLUMN_PASSWORD = "password";
    private static final String COLUMN_ROLE = "role"; // Phân quyền

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_NAME + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_PHONE + " TEXT UNIQUE," + COLUMN_PASSWORD + " TEXT, " +
                COLUMN_ROLE + " TEXT DEFAULT 'user')";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    // Hàm thêm tài khoản mới (chỉ lưu số điện thoại)
    public boolean insertUser(String phone) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_PHONE, phone);
        values.put(COLUMN_PASSWORD, ""); // Chưa có mật khẩu
        values.put(COLUMN_ROLE, "user"); // Mặc định là user

        long result = db.insert(TABLE_NAME, null, values);
        db.close();

        return result != -1; // Nếu thêm thành công thì result trả về ID hàng vừa thêm, nếu lỗi thì trả về -1
    }
    // Cập nhật mật khẩu khi người dùng nhập trên màn hình thứ 2
    public boolean updatePassword(String phone, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_PASSWORD, password);

        int rowsAffected = db.update(TABLE_NAME, values, COLUMN_PHONE + "=?", new String[]{phone});
        db.close();
        return rowsAffected > 0;
    }

    // Kiểm tra xem số điện thoại đã tồn tại hay chưa
    public boolean checkUser(String phone) {
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT * FROM " + TABLE_NAME + " WHERE " + COLUMN_PHONE + "=?";
        Cursor cursor = db.rawQuery(query, new String[]{phone});
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        db.close();
        return exists;
    }

    // Kiểm tra xem số điện thoại có tồn tại trong database không
    public boolean checkUserExists(String phone) {
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT * FROM " + TABLE_NAME + " WHERE " + COLUMN_PHONE + "=?";
        Cursor cursor = db.rawQuery(query, new String[]{phone});
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        db.close();
        return exists;
    }

    public boolean insertOrUpdateUser(String name, String phone, String gender, String selectedImagePath) {
        return false;
    }

    public boolean insertUser(String fullName, String password) {
        return false;
    }

    public boolean deleteUser(String phone) {
        return false;
    }

    // Kiểm tra đăng nhập và trả về vai trò user/admin
    // Kiểm tra đăng nhập và trả về vai trò user/admin
    public String checkLogin(String phone, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT " + COLUMN_ROLE + " FROM " + TABLE_NAME +
                " WHERE " + COLUMN_PHONE + "=? AND " + COLUMN_PASSWORD + "=?", new String[]{phone, password});

        if (cursor.moveToFirst()) {
            String role = cursor.getString(0);
            cursor.close();
            db.close();
            return role;
        }

        cursor.close();
        db.close();
        return null; // Sai tài khoản hoặc mật khẩu
    }
    // Đặt tài khoản làm admin
    public boolean setAdmin(String phone) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_ROLE, "admin");

        int rowsAffected = db.update(TABLE_NAME, values, COLUMN_PHONE + "=?", new String[]{phone});
        db.close();
        return rowsAffected > 0;
    }

}
