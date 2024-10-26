package com.mks.learn.concept.abtract;

public class EmployeeImpl extends AbstractEmployee{

    public EmployeeImpl() {
        System.out.println("Child->EmployeeImpl Constructor");
    }

    @Override
    public void createEmp() throws Exception {
        System.out.println("Child->createEmp Method");
    }

    @Override
    protected void createEmp1() throws Exception {
        System.out.println("Child->createEmp1 Method");
    }
}
