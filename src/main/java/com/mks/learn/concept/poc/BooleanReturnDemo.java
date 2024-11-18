package com.mks.learn.concept.poc;

public class BooleanReturnDemo {
    public static void main(String []args) {
        System.out.println("BooleanReturnDemo...");

        if (isOkay("true")) {
            System.out.println("Okay..!");
        } else {
            System.out.println("Not Okay..!");
        }

    }

    private static boolean isOkay(String str) {
        return Boolean.valueOf(str);
    }
}
