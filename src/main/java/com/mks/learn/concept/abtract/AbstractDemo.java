package com.mks.learn.concept.abtract;

public class AbstractDemo {

    public static void main(String []args) throws Exception {

        AbstractEmployee abstractEmployee = new EmployeeImpl();

        abstractEmployee.createEmp();

        abstractEmployee.createEmp1();

        abstractEmployee.getEmplInfo();

        abstractEmployee.getFinalEmp();

        System.out.println(abstractEmployee.getClass().getClassLoader());

        System.out.println(abstractEmployee.hashCode());
    }
}
