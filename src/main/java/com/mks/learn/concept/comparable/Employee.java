package com.mks.learn.concept.comparable;

import java.math.BigInteger;

/**
 *  Point 1 : Comparable Interface is used for natural sorting.
 *
 *  Point 2: It's implements compareTo methods which need only one parameter.
 *
 *  Point 3: The class itself must implement the interface inorder to be able to compare its
 *  instance.
 */
public class Employee implements Comparable<Employee> {

    private int empId;
    private  String name;

    public Employee(int empId, String name) {
        this.empId = empId;
        this.name = name;
    }

    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public int compareTo(Employee empObj) {
        if (this.getEmpId() > empObj.getEmpId()) {
            return 1;
        } else  if (this.getEmpId() < empObj.getEmpId()) {
            return -1;
        } else {
            return 0;
        }
    }

    @Override
    public String toString() {
        return "Employee{" +
                "empId=" + empId +
                ", name='" + name + '\'' +
                '}';
    }
}
