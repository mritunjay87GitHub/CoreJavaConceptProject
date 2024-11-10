package com.mks.learn.concept.search;

public class LinearSearch {
    public static void main(String []args) {
        int []arr = {5,10,20,30,40,50};
        int key = 40;
        boolean flag = false;
        for (int i=0; i<arr.length; i++) {
           if(arr[i] == key) {
               flag = true;
               break;
           }
        }

        if (flag) {
            System.out.println("Search Success !");
        } else {
            System.out.println("Search Failed !");
        }
    }

}
