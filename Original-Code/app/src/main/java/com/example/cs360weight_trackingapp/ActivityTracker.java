package com.example.cs360weight_trackingapp;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.SimpleCursorAdapter;

import androidx.appcompat.app.AppCompatActivity;

import android.view.View;
import android.widget.ListView;

import java.util.ArrayList;

public class ActivityTracker extends AppCompatActivity {

    private DataBaseHelperWgt dataBaseHelperWgt;
    private ListView listView;
    private SimpleCursorAdapter adapter;
    private Cursor cursor;

    private Button buttonAdd, buttonSet;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tracker);

        listView = findViewById(R.id.weightListView);
        buttonAdd = findViewById(R.id.buttonAdd);

        buttonAdd.setOnClickListener(v -> {
            Intent i = new Intent(ActivityTracker.this, EditActivity.class);
            startActivity(i);
        });

        // When a row is tapped, the "id" parameter will be the row's _id from the Cursor
        listView.setOnItemClickListener((AdapterView<?> parent, android.view.View view, int position, long id) -> {
            Intent editI = new Intent(ActivityTracker.this, EditActivity.class);
            editI.putExtra(WeightData.EDIT_EXTRA, (int) id);
            startActivity(editI);
        });

        buttonSet = findViewById(R.id.buttonSet);
        buttonSet.setOnClickListener(v -> {
            Intent i = new Intent(ActivityTracker.this, ActivitySettings.class);
            startActivity(i);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (dataBaseHelperWgt == null) {
            dataBaseHelperWgt = DataBaseHelperWgt.instanceOfDatabase(this);
        }

        // IMPORTANT: CursorAdapters require a column named "_id"
        // Your table uses "id", so we alias it to "_id" here.
        SQLiteDatabase db = dataBaseHelperWgt.getReadableDatabase();
        Cursor newCursor = db.rawQuery(
                "SELECT " + DataBaseHelperWgt.COLUMN_ID + " AS _id, " +
                        DataBaseHelperWgt.COLUMN_DATE + ", " +
                        DataBaseHelperWgt.COLUMN_WEIGHT +
                        " FROM " + DataBaseHelperWgt.TABLE_WEIGHTS +
                        " ORDER BY " + DataBaseHelperWgt.COLUMN_DATE + " DESC",
                null
        );

        String[] from = { DataBaseHelperWgt.COLUMN_DATE, DataBaseHelperWgt.COLUMN_WEIGHT };
        int[] to = { R.id.textViewDate, R.id.textViewWgt };

        if (adapter == null) {
            adapter = new SimpleCursorAdapter(
                    this,
                    R.layout.layout_cell,
                    newCursor,
                    from,
                    to,
                    0
            );

            // Optional: make the row text look nicer
            adapter.setViewBinder((view, c, columnIndex) -> {
                int viewId = view.getId();

                if (viewId == R.id.textViewDate) {
                    String date = c.getString(columnIndex);
                    ((android.widget.TextView) view).setText("Date: " + date);
                    return true;
                }

                if (viewId == R.id.textViewWgt) {
                    double weight = c.getDouble(columnIndex);
                    ((android.widget.TextView) view).setText("Weight: " + weight);
                    return true;
                }

                return false;
            });

            listView.setAdapter(adapter);
        } else {
            // Swap cursor to refresh list without recreating adapter
            Cursor old = adapter.swapCursor(newCursor);
            if (old != null) old.close();
        }

        // Keep a reference so we can close it later if needed
        if (cursor != null && !cursor.isClosed()) cursor.close();
        cursor = newCursor;
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (cursor != null && !cursor.isClosed()) cursor.close();
    }
}