package com.mks.learn.concept.poc;

public class MethodCallEachOtherDemo {
    public static void main(String []args) {
          methodOne();
          //methodTwo();
    }

    private static void methodOne() {
        System.out.println("methodOne Calling...");
        methodTwo();
    }
    private static void methodTwo() {
        System.out.println("methodTwo Calling...");
        methodOne();
    }
}
