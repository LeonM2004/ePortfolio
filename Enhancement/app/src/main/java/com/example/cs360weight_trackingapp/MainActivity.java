package com.example.cs360weight_trackingapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    DataBaseHelper dataBaseHelper;
    EditText userName, userPassword;
    Button userLogIn, userSignUp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        dataBaseHelper = new DataBaseHelper(this);
        userName = findViewById(R.id.userName);
        userPassword = findViewById(R.id.userPassword);
        userLogIn = findViewById(R.id.userLogIn);
        userSignUp = findViewById(R.id.userSignUp);
        userSignUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(MainActivity.this, RegisterActivity.class);
                startActivity(i);
            }
        });
        userLogIn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                boolean isLogged = dataBaseHelper.CheckUser(userName.getText().toString(),
                        userPassword.getText().toString());
                if(isLogged) {
                    Intent i = new Intent(MainActivity.this, ActivityTracker.class);
                    startActivity(i);
                }
                else {
                    Toast.makeText(MainActivity.this, "Failed to login",
                            Toast.LENGTH_LONG).show();
                }
            }
        });
    }
}