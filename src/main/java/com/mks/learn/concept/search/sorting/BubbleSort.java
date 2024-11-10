package com.mks.learn.concept.search.sorting;

public class BubbleSort {

    public static void main(String []args) {
        System.out.println("Bubble Sort...");
        int []arr = {6,4,8,17,26,13,1};
        int temp;
        for (int i=1; i<arr.length; i++) {
            for (int j=i; j > 0; j--) {
               if (arr[j-1] > arr[j]) { // Ascending order
              // if (arr[j-1] < arr[j]) { // // Descending order
                   temp = arr[j];
                   arr[j] = arr[j-1];
                   arr[j-1] = temp;
               }
            }
        }

        for (int i=0; i<arr.length; i++) {
            System.out.println(arr[i]);
        }

    }

}
