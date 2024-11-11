package com.mks.learn.concept.sorting;

/**
 * Quicksort or partition-exchange sort, is a fast sorting algorithm, which
 * is using divide and conquer algorithm. Quicksort first divides a large
 * list into two smaller sub-lists: the low elements and the high elements.
 * Quicks

 /**
 * In each iteration, we will identify a number from left side which
 * is greater then the pivot value, and also we will identify a number
 * from right side which is less then the pivot value. Once the search
 * is done, then we exchange both numbers.
 * Quicksort can then recursively sort the sub-lists.
 *
 * The complexity of quick sort in the average case is Î˜(n log(n)) and in the worst case is Î˜(n2).
 */
public class QuickSort {

    static  int []arr = {6,4,8,17,26,13,1};
    public static void main(String []args) {
        System.out.println("QuickSort...");


          int lowerIndex = 0;
          int higherIndex = arr.length - 1;
          int []sortedArr = quickSort(lowerIndex, higherIndex);

          for (int i=0; i < sortedArr.length; i++) {
            System.out.println( sortedArr[i]);
        }
    }

    private static int[] quickSort(int lowerIndex, int higherIndex) {

        int i = lowerIndex;
        int j = higherIndex;
        int mid = (lowerIndex + higherIndex)/2;
        //Calculating pivot number, taking pivot as middle index number
        int pivot = arr[mid];
        //Divide into two array
        while (i <= j) {
            /**
             * In each iteration, we will identify a number from left side which
             * is greater then the pivot value, and also we will identify a number
             * from right side which is less then the pivot value. Once the search
             * is done, then we exchange both numbers.
             */
            while (arr[i] < pivot) { // Any Value lesser than pivot not exchanging
                i++;
            }

            while (arr[j] > pivot) { // Any value greater than pivot not exchanging
                j--;
            }

            if (i <= j) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                //move index to next on both side.
                i++;
                j--;
            }
        }

        if (lowerIndex < j) {
            quickSort(lowerIndex, j); // Calling quicksort() method recursively
        }

        if (i < higherIndex) {
            quickSort(i, higherIndex); // Calling quicksort() method recursively
        }
        return arr;
    }


}
