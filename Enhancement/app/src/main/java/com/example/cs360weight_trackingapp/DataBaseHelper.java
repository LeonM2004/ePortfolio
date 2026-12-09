package com.example.cs360weight_trackingapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Base64;

import androidx.annotation.Nullable;

import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class DataBaseHelper extends SQLiteOpenHelper {
    public static final String dataBaseName = "SignInManage.db";

    // DataBaseHelper's version is increased to 2
    public DataBaseHelper(@Nullable Context context) {
        super(context, dataBaseName, null, 2);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("create table users(username TEXT primary key, password TEXT, salt TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("drop table if exists users");
        onCreate(db);
    }

    // Statement used to generate 12-byte salt
    private byte[] saltPass() {
        SecureRandom secRand = new SecureRandom();
        byte[] salt = new byte[12];
        secRand.nextBytes(salt);
        return salt;
    }

    // Uses PBKDF2 to hash passwords while using a given salt
    private String hashPass(String password, byte[] salt) {
        try {
            int iterations = 10000;
            int keyLength = 256;
            PBEKeySpec keySpec = new PBEKeySpec(password.toCharArray(), salt, iterations, keyLength);
            SecretKeyFactory factoryKey =
                    SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
            byte[] hash = factoryKey.generateSecret(keySpec).getEncoded();
            return Base64.encodeToString(hash, Base64.NO_WRAP);
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
            throw new RuntimeException("Password hashing error", e);
        }
    }

    // Inserts the user's login credentials along with the hashed password
    public boolean InsertData(String username, String password) {
        SQLiteDatabase myDataBase = this.getWritableDatabase();

        // Responsible for hashing/salting the contents of a given password
        byte[] salt = saltPass();
        String passHashed = hashPass(password, salt);
        String saltString = Base64.encodeToString(salt, Base64.NO_WRAP);

        ContentValues contentVals = new ContentValues();
        contentVals.put("username", username);
        contentVals.put("password", passHashed);
        contentVals.put("salt", saltString);
        long result = myDataBase.insert("users", null, contentVals);
        return result != -1;
    }

    public boolean CheckUserName(String username) {
        SQLiteDatabase myData = this.getWritableDatabase();
        Cursor cursor = myData.rawQuery("select * from users where username = ?",
                new String[]{username});
        // boolean is used to check if a user currently exists or not
        boolean userExists = cursor.getCount() > 0;
        cursor.close();
        return userExists;
    }

    public boolean CheckUser(String username, String userPassword) {
        SQLiteDatabase myData = this.getWritableDatabase();

        Cursor cursor = myData.rawQuery("select password, salt from users where username = ?",
                new String[]{username});

        if(cursor.moveToFirst()) {
            String hashStored = cursor.getString(0);
            String saltStored = cursor.getString(1);
            cursor.close();

            // Ends process if either values turn up nothing
            if(hashStored == null || saltStored == null) {
                return false;
            }

            // Stored salt is decoded and the login password is hashed
            byte[] salt = Base64.decode(saltStored, Base64.NO_WRAP);
            String hashLogin = hashPass(userPassword, salt);

            // Compares the stored hash to the newly created hash for password
            return hashStored.equals(hashLogin);
        }

        cursor.close();
        return false;
    }
}