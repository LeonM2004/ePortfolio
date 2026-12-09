package com.example.cs360weight_trackingapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.AdapterView;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import android.widget.ListView;

import java.util.ArrayList;

public class ActivityTracker extends AppCompatActivity {

    private DataBaseHelperWgt dataBaseHelperWgt;
    private ListView listView;
    private WeightDataAdapter adapter;
    private ArrayList<WeightData> weightList;

    private Button buttonAdd, buttonSet;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tracker);

        listView = findViewById(R.id.weightListView);
        buttonAdd = findViewById(R.id.buttonAdd);
        buttonSet = findViewById(R.id.buttonSet);

        // dataBaseHelperWgt calls upon a specific database instance and new weightList is made
        dataBaseHelperWgt = DataBaseHelperWgt.instanceOfDatabase(this);
        weightList = new ArrayList<>();

        // Calls upon WeightDataAdapter.java to catalogue the information of the weight data
        adapter = new WeightDataAdapter(this, weightList);
        listView.setAdapter(adapter);

        buttonAdd.setOnClickListener(v -> {
            Intent i = new Intent(ActivityTracker.this, EditActivity.class);
            startActivity(i);
        });

        // Calls upon an instance of WeightData to make changes on either the weight or date
        listView.setOnItemClickListener((AdapterView<?> parent, android.view.View view, int position,
                                         long id) -> {
            WeightData selectedWeight = weightList.get(position);
            Intent editI = new Intent(ActivityTracker.this, EditActivity.class);
            editI.putExtra(WeightData.EDIT_EXTRA, selectedWeight.getID());
            startActivity(editI);
        });

        buttonSet.setOnClickListener(v -> {
            Intent i = new Intent(ActivityTracker.this, ActivitySettings.class);
            startActivity(i);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();

        // The original unordered weightList is cleared to obtain new weightList data
        weightList.clear();
        weightList.addAll(dataBaseHelperWgt.getAllWeightData());
        // adapter notifies that the data has been changed
        adapter.notifyDataSetChanged();
    }
}