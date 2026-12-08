package com.example.cs360weight_trackingapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;
public class DataBaseHelperGoal extends SQLiteOpenHelper {

    public static final String dataBaseName = "GoalData.db";

    public DataBaseHelperGoal(@Nullable Context context) {
        super(context, dataBaseName, null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("create table users(goalWeight TEXT primary key)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("drop table if exists users");
    }

    public boolean InsertData(double goal) {
        SQLiteDatabase myDataBase = this.getWritableDatabase();
        ContentValues contentVals = new ContentValues();
        contentVals.put("goal", goal);
        long result = myDataBase.insert("goalWeight", null, contentVals);
        if(result == -1) {
            return false;
        } else
            return true;
    }


}
