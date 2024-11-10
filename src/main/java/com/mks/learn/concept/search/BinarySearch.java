package com.mks.learn.concept.search;

public class BinarySearch {
    public static void main(String []args) {

        binarySearch(30);

        int index = binarySearchFindIndex(30);

        System.out.println("Index=="+index);
    }

    public static void binarySearch(int searchValue) {
        int []arr = {5,10,20,30,40,50};

        int l = 0, h = arr.length - 1, mid = 0;

        boolean flag = false;

        while (l<=h) {
            mid = (l+h)/2;
            if (arr[mid] == searchValue) {
                flag = true;
                break;
            } else if (arr[mid] > searchValue) {
                h = mid - 1;
            } else {
                l = mid + 1;
            }
        }

        if (flag) {
            System.out.println("Search Success...");
        } else {
            System.out.println("Search Failed...");
        }
    }

    public static int binarySearchFindIndex(int searchValue) {
        int []arr = {5,10,20,30,40,50};

        if (arr == null) {
            return - 1;
        }
        int l = 0, h = arr.length - 1, mid = 0;

        while (l<=h) {

            mid = (l+h)/2;

            if (arr[mid] > searchValue) {
                h = mid - 1;
            } else {
                l = mid + 1;
            }
        }

        if (arr[mid] == searchValue) {
            return mid;
        }
        return -1;
    }
}
