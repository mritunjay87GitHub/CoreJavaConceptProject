package com.mks.learn.concept.sorting;

/**
 *
 *
 * 		The array is searched sequentially and unsorted items are moved
 *         and inserted into the sorted sub-list (in the same array). This
 *         algorithm is not suitable for large data sets as its average and
 *         worst case complexity are of O(n^2), where n is the number of
 *         items.
 */
public class InsertionSort {
    public static void main(String []args) {
        System.out.println("Insertion Sort...");
        int []arr = {6,4,8,17,26,13,1};
        for (int i=0; i<arr.length; i++) {
            for (int j=i+1; j < arr.length; j++) {

            }
        }

        for (int i=0; i<arr.length; i++) {
            System.out.println(arr[i]);
        }

    }
}
