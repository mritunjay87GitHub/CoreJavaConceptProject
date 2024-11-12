package com.mks.learn.concept.overridedemo;

public class OverrideController {

    public static void main(String []args) {
        System.out.println("Start...");

        Organization organization = new Organization();
        Employee employee = new Employee();
        Organization empOrg = new Employee();


        organization.display();
        employee.display();
        empOrg.display();

        System.out.println("Count=="+organization.count);
        System.out.println("Count=="+employee.count);
        System.out.println("Count=="+empOrg.count);

    }

}
