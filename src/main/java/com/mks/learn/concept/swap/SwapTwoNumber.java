package com.mks.learn.concept.swap;

public class SwapTwoNumber {

    public static void main(String []args) {

        System.out.println("swapTwoNumber calling...");
        swapTwoNumber();
        System.out.println("swapTwoNumberWithoutTemp calling...");
        swapTwoNumberWithoutTemp();

    }

    public static void swapTwoNumber(){
        int a = 10, b = 20;
        int temp = a;
        a = b;
        b = temp;

        System.out.println("a = "+a+"\nb = "+b);
    }

    public static void swapTwoNumberWithoutTemp(){
        int c = 30, d = 40;
        c = c+d;
        d = c-d;
        c = c-d;


        System.out.println("c = "+c+"\nd = "+d);
    }

}
