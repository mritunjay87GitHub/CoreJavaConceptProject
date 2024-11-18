package com.mks.learn.concept.poc;

public class MethodOverload {
    public static void main(String []args) {
        System.out.println("Start...");
         display();
         display("Hello");
         display("Hello",5);
         display(6,"Hello");

    }

    private static void display() {
        System.out.println("Default Display...");
    }
    private static void display(String msg) {
        System.out.println("msg="+msg);
    }
    private static void display(String msg, int count) {
        System.out.println("msg="+msg+", Count="+count);
    }

    private static void display(int count ,String msg) {
        System.out.println("msg="+msg+", Count="+count);
    }
}
