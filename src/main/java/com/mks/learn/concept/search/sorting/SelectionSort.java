package com.mks.learn.concept.search.sorting;

public class SelectionSort {
    public static void main(String []args) {
        System.out.println("Selection Sort...");
        int []arr = {6,4,8,17,26,13,1};
        for (int i=0; i<arr.length; i++) {
            int index = i;
            for (int j=i+1; j < arr.length; j++) {
                if (arr[j] > arr[index]) { // Ascending order
                //if (arr[j] < arr[index]) { // // Descending order
                    index = j;
                }
                int smallerNumber = arr[index];
                arr[index] = arr[i];
                arr[i] = smallerNumber;
            }
        }

        for (int i=0; i<arr.length; i++) {
            System.out.println(arr[i]);
        }

    }
}
