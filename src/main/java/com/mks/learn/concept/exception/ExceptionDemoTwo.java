package com.mks.learn.concept.exception;

import static java.lang.invoke.MethodHandles.throwException;

public class ExceptionDemoTwo {
    public static void main(String []args) throws Exception {
        int key = 3;
        switch (key) {
            case 1:
                try {
                    calling("mritunjay");
                } catch (Exception exception) {
                    exception.printStackTrace();
                }
                break;
            case 2:
                throwException();
                System.out.println("After throwing Exception");
                break;
            case 3:
                throwRuntimeException();
                System.out.println("After throwing Exception");
                break;
        }
    }


    private static void calling(String  name) {
        throw new NumberFormatException();
    }
    private static void throwException() throws CustomException{
        throw new CustomException();
    }

    static void throwRuntimeException() {
        throw new CustomRuntimeException();
    }
}
