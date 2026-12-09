package com.example.cs360weight_trackingapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class EditActivity extends AppCompatActivity {

    EditText editWgt, editDate;
    Button saveButton, cancelButton, delButton;
    WeightData selectWeight;
    DataBaseHelperWgt dataBaseHelperWgt;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit);
        dataBaseHelperWgt = DataBaseHelperWgt.instanceOfDatabase(this);
        startWidgets();
        CheckForEdit();
    }
    private void startWidgets() {
        editWgt = findViewById(R.id.editTextText);
        editDate = findViewById(R.id.editTextText2);
        saveButton = findViewById(R.id.button6);
        cancelButton = findViewById(R.id.button7);
        // Takes the user back to the tracker section without any changes made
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
                // Inserts new weight data into the database
                if(selectWeight == null) {
                    dataBaseHelperWgt.insertWeightData(date, weight);
                    Toast.makeText(EditActivity.this,
                            "Weight Data Added", Toast.LENGTH_LONG).show();
                }
                // Inserts changes made onto preexisting weight data in the database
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
                // Deletes a specific weight data from the database
                if(selectWeight != null) {
                    dataBaseHelperWgt.deleteData(selectWeight);
                    Toast.makeText(EditActivity.this,
                            "Weight Data Deleted", Toast.LENGTH_LONG);
                }
                finish();
            }
        });
    }

    // Checks if any changes are made within the WeightData files
    private void CheckForEdit() {
        Intent prevI = getIntent();
        int passedID = prevI.getIntExtra(WeightData.EDIT_EXTRA, -1);

        // Gets the contents of a passed weight data if it exists
        if(passedID != -1) {
            selectWeight = dataBaseHelperWgt.getIDWeight(passedID);
        }

        // Will display the delete button if the data is being edited
        if(selectWeight != null) {
            editDate.setText(selectWeight.getDate());
            editWgt.setText(String.valueOf(selectWeight.getWeight()));
            delButton.setVisibility(View.VISIBLE);
        }
        // Delete button does not appear when data is being added
        else {
            delButton.setVisibility(View.INVISIBLE);
        }
    }

}