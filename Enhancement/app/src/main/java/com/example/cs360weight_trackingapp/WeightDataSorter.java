package com.example.cs360weight_trackingapp;

import java.util.ArrayList;
public class WeightDataSorter {

    // public method to that's called upon for usage by the GetAllWeightData method
    // in DataBaseHelperWgt.java
    public static void quickSortWeight(ArrayList<WeightData> list) {
        if (list == null || list.size() <= 1) {
            return;
        }
        quickSort(list, 0, list.size() - 1);
    }

    // quickSort, partition, and swap methods are organized from lowest-to-highest
    private static void quickSort(ArrayList<WeightData> list, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(list, low, high);
            quickSort(list, low, pivotIndex - 1);
            quickSort(list, pivotIndex + 1, high);
        }
    }

    private static int partition(ArrayList<WeightData> list, int low, int high) {
        double pivot = list.get(high).getWeight();
        int i = low - 1;

        for (int j = low; j < high; j++) {

            if(list.get(j).getWeight() <= pivot) {
                i++;
                swap(list, i, j);
            }
        }
        swap(list, i + 1, high);
        return i + 1;
    }

    // Swaps out the variables for proper sorting
    private static void swap(ArrayList<WeightData> list, int i, int j) {
        WeightData tempWeight = list.get(i);
        list.set(i, list.get(j));
        list.set(j, tempWeight);
    }

}

// Source for QuickSort method: https://www.geeksforgeeks.org/dsa/quick-sort-algorithm/
