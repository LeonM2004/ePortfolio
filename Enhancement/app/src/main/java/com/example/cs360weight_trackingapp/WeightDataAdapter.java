package com.example.cs360weight_trackingapp;


import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;


public class WeightDataAdapter extends ArrayAdapter<WeightData> {
    public WeightDataAdapter(Context context, ArrayList<WeightData> weights) {
        super(context, 0, weights);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        WeightData data = getItem(position);

        if(convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.layout_cell,
                    parent, false);
        }

        // Finds the data inputted for Date and Weight respectively to display them
        TextView tVDate = convertView.findViewById(R.id.textViewDate);
        TextView tVWeight = convertView.findViewById(R.id.textViewWgt);
        tVDate.setText(data.getDate());
        tVWeight.setText("Weight: "+ data.getWeight() +" (lbs)");

        return convertView;
    }
}