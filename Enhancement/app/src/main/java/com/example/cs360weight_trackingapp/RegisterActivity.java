package com.example.cs360weight_trackingapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.annotation.Nullable;

public class RegisterActivity extends AppCompatActivity {

    EditText userName, userPassword, userConfirm;
    Button userRegister, userLogIn;
    DataBaseHelper dataBaseHelper;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);
        userName = findViewById(R.id.userName);
        userPassword = findViewById(R.id.userPassword);
        userConfirm = findViewById(R.id.userConfirm);
        userRegister = findViewById(R.id.userRegister);
        dataBaseHelper = new DataBaseHelper(this);
        userLogIn = findViewById(R.id.userLogIn);
        userLogIn.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                Intent i = new Intent(RegisterActivity.this, MainActivity.class);
                startActivity(i);
            }
        });
        userRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String user, pass, conPass;
                user = userName.getText().toString();
                pass = userPassword.getText().toString();
                conPass = userConfirm.getText().toString();
                if(user.equals("") || pass.equals("") || conPass.equals("")) {
                    Toast.makeText(RegisterActivity.this,
                            "Please fill every field", Toast.LENGTH_LONG).show();
                }
                else {
                    if (pass.equals(conPass)) {
                        // Registration proceeds as normal
                        if(dataBaseHelper.CheckUserName(user)) {
                            Toast.makeText(RegisterActivity.this,
                                    "User already exists", Toast.LENGTH_LONG).show();
                        }
                        else {
                            boolean success = dataBaseHelper.InsertData(user, pass);
                            if (success) {
                                Toast.makeText(RegisterActivity.this,
                                        "Sign-In successful", Toast.LENGTH_LONG).show();
                            } else {
                                Toast.makeText(RegisterActivity.this,
                                        "Sign-In failed", Toast.LENGTH_LONG).show();
                            }
                        }
                    }
                    else {
                        Toast.makeText(RegisterActivity.this,
                                "Mismatched passwords", Toast.LENGTH_LONG).show();
                    }
                }
            }
        });

    }
}