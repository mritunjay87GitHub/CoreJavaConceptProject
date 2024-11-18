package com.mks.learn.concept.poc;

public class ClassNotFoundDemo {
    public static void main(String []args) {
        System.out.println("Start...");

        try {
            claaNotFoundException();
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    private static void claaNotFoundException() throws ClassNotFoundException {
        System.out.println(ClassLoader.getSystemClassLoader());
        ClassLoader.getPlatformClassLoader().loadClass("com.mks.learn.concept.poc.xyz");
    }
}
