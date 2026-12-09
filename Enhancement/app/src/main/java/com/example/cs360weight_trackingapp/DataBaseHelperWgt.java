package com.example.cs360weight_trackingapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import java.util.ArrayList;

public class DataBaseHelperWgt extends SQLiteOpenHelper {

    private static DataBaseHelperWgt dBHelperWgt;
    public static final String dataBaseName = "WeightData.db";
    public static final String TABLE_WEIGHTS = "dailyweight";
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_DATE = "date";
    public static final String COLUMN_WEIGHT = "weight";

    public DataBaseHelperWgt(@Nullable Context context) {
        super(context, dataBaseName, null, 1);
    }

    public static DataBaseHelperWgt instanceOfDatabase(Context context) {
        if (dBHelperWgt == null) {
            dBHelperWgt = new DataBaseHelperWgt(context);
        }

        return dBHelperWgt;
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_TABLE = "create table " + TABLE_WEIGHTS + " ("
                + COLUMN_ID + " INTEGER primary key autoincrement," + COLUMN_DATE +
                " text," + COLUMN_WEIGHT + " real)";
        db.execSQL(CREATE_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("drop table if exists " + TABLE_WEIGHTS);
        onCreate(db);
    }

    // Method used to insert the user's daily weight data (date and weight)
    public boolean insertWeightData(String date, double weight) {
        SQLiteDatabase myData = this.getWritableDatabase();
        ContentValues contentVals = new ContentValues();
        contentVals.put(COLUMN_DATE, date);
        contentVals.put(COLUMN_WEIGHT, weight);
        long result = myData.insert(TABLE_WEIGHTS, null, contentVals);
        if (result == -1) {
            return false;
        } else return true;
    }

    // WeightData method to get the contents of a singular weight
    public WeightData getIDWeight(int id) {
        SQLiteDatabase myData = this.getReadableDatabase();
        Cursor cursor = myData.rawQuery("select * from " + TABLE_WEIGHTS +
                " where " + COLUMN_ID + " =?", new String[]{String.valueOf(id)});

        // Process used to gather the contents of a single instance of weight data
        WeightData singleWeight = null;
        if (cursor.moveToFirst()) {
            int recorded = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID));
            String date = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DATE));
            double weight = cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_WEIGHT));
            singleWeight = new WeightData(recorded, date, weight);
        }
        cursor.close();
        return singleWeight;
    }

    // Compiles every instance of weight data
    public ArrayList<WeightData> getAllWeightData() {
        ArrayList<WeightData> weightList = new ArrayList<>();
        SQLiteDatabase myData = this.getReadableDatabase();

        Cursor cursor = myData.rawQuery("select * from " + TABLE_WEIGHTS +
                " order by " + COLUMN_ID + " desc", null);

        while (cursor.moveToNext()) {
            int id = cursor.getInt(0);
            String date = cursor.getString(1);
            double weight = cursor.getDouble(2);
            WeightData wd = new WeightData(id, date, weight);
            weightList.add(wd);
        }
        cursor.close();

        // Calls upon the quickSortWeight method to initiate the quickSort
        WeightDataSorter.quickSortWeight(weightList);

        return weightList;
    }

    // Checks the changes made to certain data
    public int updateData(WeightData data) {
        SQLiteDatabase myData = this.getWritableDatabase();
        ContentValues contentVals = new ContentValues();
        contentVals.put(COLUMN_DATE, data.getDate());
        contentVals.put(COLUMN_WEIGHT, data.getWeight());
        int changedRow = myData.update(TABLE_WEIGHTS, contentVals, COLUMN_ID + " =? ",
                new String[]{String.valueOf(data.getID())});
        return changedRow;
    }

    // Removes selected data when prompted
    public int deleteData(WeightData data) {
        SQLiteDatabase myData = this.getWritableDatabase();
        int removed = myData.delete(TABLE_WEIGHTS, COLUMN_ID + " =? ",
                new String[]{String.valueOf(data.getID())});
        return removed;
    }
}