package com.mks.learn.concept.exception;

public class ExceptionDemoOne {
    public static void main(String []args) {
        int key = 3;
        switch (key) {
            case 1:
                int i = get();
                System.out.println("i="+i);
                break;
            case 2:
                int j = add();
                System.out.println("j="+j);
                break;
            case 3:
                int k = show();
                System.out.println("k="+k);
                break;
        }
    }

    private static int get() {
        try {
            System.out.println("get() >>> Try...");
            return 1;
        } catch (Exception exception) {
            System.out.println("get() >>> Catch...");
            return 2;
        } finally {
            System.out.println("get() >>> Finally...");
            return 3;
        }

        //return 4; // Unreachable statement
    }

    private static int add() {
        int i = 4/0;
        try {
            System.out.println("add() >>> Try...");
            return 1;
        } catch (Exception exception) {
            System.out.println("add() >>> Catch...");
            return 2;
        } finally {
            System.out.println("add() >>> Finally...");
            return 3;
        }

        //return 4; // Unreachable statement
    }

    private static int show() {
        try {
            int i = 4/0;
            System.out.println("show() >>> Try...");
            return 1;
        } catch (Exception exception) {
            System.out.println("show() >>> Catch...");
            return 2;
        } finally {
            System.out.println("add() >>> Finally...");
            return 3;
        }

        //return 4; // Unreachable statement
    }
}
