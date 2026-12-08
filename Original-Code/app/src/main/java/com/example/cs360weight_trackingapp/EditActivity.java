package com.example.cs360weight_trackingapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Date;

public class EditActivity extends AppCompatActivity {

    EditText editWgt, editDate;
    Button saveButton, cancelButton, delButton;
    WeightData selectWeight;
    DataBaseHelperWgt dataBaseHelperWgt;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit);
        startWidgets();
        CheckForEdit();
        dataBaseHelperWgt = new DataBaseHelperWgt(this);
    }
    private void startWidgets() {
        editWgt = findViewById(R.id.editTextText);
        editDate = findViewById(R.id.editTextText2);
        saveButton = findViewById(R.id.button6);
        cancelButton = findViewById(R.id.button7);
        cancelButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Intent i = new Intent(EditActivity.this, ActivityTracker.class);
                startActivity(i);
            }
        });
        saveButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                String date;
                double weight;
                date = editDate.getText().toString();
                weight = Double.parseDouble(editWgt.getText().toString());
                if(selectWeight == null) {
                    int id = WeightData.wgtDataArray.size();
                    dataBaseHelperWgt.insertWeightData(id, date, weight);
                    Toast.makeText(EditActivity.this,
                            "Weight Data Added", Toast.LENGTH_LONG).show();
                }
                else {
                    selectWeight.setDate(date);
                    selectWeight.setWeight(weight);
                    dataBaseHelperWgt.updateData(selectWeight);
                    Toast.makeText(EditActivity.this,
                            "Weight Data Updated", Toast.LENGTH_LONG).show();
                }

                finish();
            }
        });
        delButton = findViewById(R.id.button4);
        delButton.setOnClickListener(new View.OnClickListener() {

            public void onClick(View v) {
                if(selectWeight != null) {
                    dataBaseHelperWgt.deleteData(selectWeight);
                }
            }
        });
    }

    private void CheckForEdit() {
        Intent prevI = getIntent();

        int passedID = prevI.getIntExtra(WeightData.EDIT_EXTRA, -1);
        selectWeight = WeightData.getDataID(passedID);

        if(selectWeight != null) {
            editDate.setText(selectWeight.getDate());
            editWgt.setText((int) selectWeight.getWeight());
        }
        else {
            delButton.setVisibility(View.INVISIBLE);
        }
    }

}