package com.example.cs360weight_trackingapp;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import android.telephony.SmsManager;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class ActivitySettings extends AppCompatActivity {

    EditText editPhoNo, editGoal, editSMS;
    Button butSMS, butApply, butMenu;
    DataBaseHelperGoal dbhGoal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        editPhoNo = findViewById(R.id.editTextText2);
        editGoal = findViewById(R.id.editTextText4);
        editSMS = findViewById(R.id.editTextText5);

        butSMS = findViewById(R.id.buttonSMS);
        butSMS.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SmsManager smsManager = SmsManager.getDefault();
                smsManager.sendTextMessage(
                        editPhoNo.getText().toString(),
                        null,
                        editSMS.getText().toString(),
                        null,
                        null);
            }
        });

        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.SEND_SMS) != PackageManager.PERMISSION_GRANTED) {
            Log.d("CS360WEIGHT_TRACKINGAPP", "Permission is not granted, requesting");
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.SEND_SMS}, 123);
            butSMS.setEnabled(false);
        } else {
            Log.d("CS360WEIGHT_TRACKINGAPP", "Permission is granted");
        }

        butMenu = findViewById(R.id.buttonMenu);
        butMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(ActivitySettings.this, ActivityTracker.class);
                startActivity(i);
            }
        });

        butApply = findViewById(R.id.buttonAdd);
        butApply.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double goalWeight;
                goalWeight = Double.parseDouble(editGoal.getText().toString());
                boolean success = dbhGoal.InsertData(goalWeight);
                if(success) {
                    Toast.makeText(ActivitySettings.this,
                            "Goal weight added", Toast.LENGTH_LONG).show();
                }
                else {
                    Toast.makeText(ActivitySettings.this,
                            "Goal weight cannot be empty", Toast.LENGTH_LONG).show();
                }

            }
        });
    }
}