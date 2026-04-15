package com.f55124086.utsproject;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    public static final String DATABASE_NAME = "pendataan.db";
    public static final String TABLE_USERS = "users";
    public static final String TABLE_MAHASISWA = "mahasiswa";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE_USERS + " (ID INTEGER PRIMARY KEY AUTOINCREMENT, username TEXT, password TEXT)");
        db.execSQL("CREATE TABLE " + TABLE_MAHASISWA + " (ID INTEGER PRIMARY KEY AUTOINCREMENT, nim TEXT, nama TEXT, jurusan TEXT)");
        insertSeedMahasiswa(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_MAHASISWA);
        onCreate(db);
    }

    // --- Operasi User (Login/Register) ---
    public boolean addUser(String username, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("username", username);
        contentValues.put("password", password);
        long result = db.insert(TABLE_USERS, null, contentValues);
        return result != -1;
    }

    public boolean checkUser(String username, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_USERS + " WHERE username=? AND password=?", new String[]{username, password});
        int count = cursor.getCount();
        cursor.close();
        return count > 0;
    }

    // --- Operasi Mahasiswa ---
    public boolean addMahasiswa(String nim, String nama, String jurusan) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("nim", nim);
        contentValues.put("nama", nama);
        contentValues.put("jurusan", jurusan);
        long result = db.insert(TABLE_MAHASISWA, null, contentValues);
        return result != -1;
    }

    public List<Mahasiswa> getAllMahasiswa() {
        List<Mahasiswa> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_MAHASISWA, null);
        if (cursor.moveToFirst()) {
            do {
                list.add(new Mahasiswa(cursor.getInt(0), cursor.getString(1), cursor.getString(2), cursor.getString(3)));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }

    private void insertSeedMahasiswa(SQLiteDatabase db) {
        ContentValues first = new ContentValues();
        first.put("nim", "2301001");
        first.put("nama", "Andi Pratama");
        first.put("jurusan", "Informatika");
        db.insert(TABLE_MAHASISWA, null, first);

        ContentValues second = new ContentValues();
        second.put("nim", "2301002");
        second.put("nama", "Siti Amelia");
        second.put("jurusan", "Sistem Informasi");
        db.insert(TABLE_MAHASISWA, null, second);

        ContentValues third = new ContentValues();
        third.put("nim", "2301003");
        third.put("nama", "Budi Santoso");
        third.put("jurusan", "Teknik Komputer");
        db.insert(TABLE_MAHASISWA, null, third);
    }
}