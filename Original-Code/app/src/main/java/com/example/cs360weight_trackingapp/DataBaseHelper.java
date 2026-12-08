package com.example.cs360weight_trackingapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class DataBaseHelper extends SQLiteOpenHelper {
    public static final String dataBaseName = "SignInManage.db";

    public DataBaseHelper(@Nullable Context context) {
        super(context, dataBaseName, null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("create table users(username TEXT primary key, password TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("drop table if exists users");
    }

    public boolean InsertData(String username, String password) {
        SQLiteDatabase myDataBase = this.getWritableDatabase();
        ContentValues contentVals = new ContentValues();
        contentVals.put("username", username);
        contentVals.put("password", password);
        long result = myDataBase.insert("users", null, contentVals);
        if(result == -1) { return false; }
        else return true;
    }

    public boolean CheckUserName(String username) {
        SQLiteDatabase myData = this.getWritableDatabase();
        Cursor cursor = myData.rawQuery("select * from users where username = ?",
                new String[]{username});
        if(cursor.getCount() > 0) {
            return true;
        }
        else
            return false;
    }

    public boolean CheckUser(String username, String userPassword) {
        SQLiteDatabase myData = this.getWritableDatabase();
        Cursor cursor = myData.rawQuery("select * from users where username = ?" +
                        "and password = ?",
                new String[]{username, userPassword});
        if(cursor.getCount() > 0) {
            return true;
        }
        else
            return false;
    }
}
