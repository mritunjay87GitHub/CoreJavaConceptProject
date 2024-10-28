package com.mks.learn.concept.comparable;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ComparableDemo {

    public static void main(String []args) {

        Employee employee1 = new Employee(104,"mks");
        Employee employee2 = new Employee(102,"aks");
        Employee employee3 = new Employee(101,"kks");
        Employee employee4 = new Employee(105,"amks");
        Employee employee5 = new Employee(103,"mmks");

        List<Employee>  employeeList = Arrays.asList(employee1, employee2, employee3, employee4,employee5);

        System.out.println("Before Sorting>>>>");
        System.out.println(employeeList);

        System.out.println("After Sorting>>>>");
        Collections.sort(employeeList);
        System.out.println(employeeList);

        System.out.println("Reverse Sorting>>>>");
        Collections.reverse(employeeList);
        System.out.println(employeeList);

        System.out.println("shuffle List>>>>");
        Collections.shuffle(employeeList);
        System.out.println(employeeList);
    }
}
