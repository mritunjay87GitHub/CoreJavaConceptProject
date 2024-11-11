package com.mks.learn.concept.poc;

import java.util.Arrays;

public class ReverseNumberStringDemo {
    public static void main(String []args) {
        System.out.println("reverseNumber calling...");
        reverseNumber(1243);
        System.out.println("reverseString calling...");
        reverseString("ABC");
    }

    public static void reverseNumber(int number) {
        int reverseNumber = 0, rem = 0;
        while (number != 0) {
            rem = number%10;
            reverseNumber = reverseNumber*10 + rem;
            number = number/10;
        }

        System.out.println("After reversion Number==="+reverseNumber);
    }

    public static void reverseString(String str) {

        String reverseStr = "";

        char []chars = str.toCharArray();

        for (int i=chars.length-1; i >=0 ; i--) {
            reverseStr = reverseStr+chars[i];
        }

        System.out.println("After reversion Number==="+reverseStr);
    }

}
