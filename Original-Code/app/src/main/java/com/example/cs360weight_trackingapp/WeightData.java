package com.example.cs360weight_trackingapp;

import java.util.ArrayList;
import java.util.Date;

public class WeightData {
    public static ArrayList<WeightData> wgtDataArray = new ArrayList<>();
    public static String EDIT_EXTRA = "dataEdit";
    private int id;
    private String date;
    private double weight;

    public WeightData(int id, String date, double weight) {
        this.id = id;
        this.date = date;
        this.weight = weight;
    }

    public static WeightData getDataID(int passedID) {

        for(WeightData wd : wgtDataArray) {
            if(wd.getID() == passedID) {
                return wd;
            }
        }
        return null;
    }

    public int getID() { return id; }
    public void setID(int id) {
        this.id = id;
    }
    public String getDate() {
        return date;
    }
    public void setDate(String date) {
        this.date = date;
    }

    public double getWeight() { return weight; }
    public void setWeight(double weight) { this.weight = weight; }

}
