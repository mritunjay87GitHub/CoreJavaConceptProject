package com.mks.learn.concept.executionflow;

public class Child extends Parent {

    static {
        System.out.println("Child Static Block");
    }

    {
        System.out.println("Child Instance Block");
    }

    public Child() {
        System.out.println("Child Default Constructor");
    }

    public Child(String name) {
        System.out.println("Parent Parameter Constructor : (name) : "+name);
    }
}
