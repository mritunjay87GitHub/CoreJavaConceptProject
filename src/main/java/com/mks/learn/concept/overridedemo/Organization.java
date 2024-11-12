package com.mks.learn.concept.overridedemo;

public class Organization {

    public int count = 200;

    /**
     * When we comment this method , it throw compile time error
     * Error : The method display() is undefined for the type Organization
     */
    public void display() {
        System.out.println("Organization Display");
    }
}
