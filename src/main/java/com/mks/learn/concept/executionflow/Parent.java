package com.mks.learn.concept.executionflow;

public class Parent {

    static {
        System.out.println("Parent Static Block");
    }

    {
        System.out.println("Parent Instance Block");
    }

    public Parent() {
        System.out.println("Parent Default Constructor");
    }

    public Parent(String name) {
        System.out.println("Parent Parameter Constructor : (name) : "+name);
    }
}
