package com.mks.learn.concept.sorting;

/*
 * Def 1 :
 *
 * The selection sort is a combination of searching and sorting. During each
 * pass, the unsorted element with the smallest (or largest) value is moved
 * to its proper position in the array. The number of times the sort passes
 * through the array is one less than the number of items in the array. In
 * the selection sort, the inner loop finds the next smallest (or largest)
 * value and the outer loop places that value into its proper location.
 *
 * Def 2 :
 *
 * his sorting algorithm is an in-place comparison-based algorithm in which
 * the list is divided into two parts, the sorted part at the left end and
 * the unsorted part at the right end. Initially, the sorted part is empty
 * and the unsorted part is the entire list.
 *
 * This algorithm is not suitable for large data sets as its average and
 * worst case complexities are of O(n^2), where n is the number of items.
 */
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
