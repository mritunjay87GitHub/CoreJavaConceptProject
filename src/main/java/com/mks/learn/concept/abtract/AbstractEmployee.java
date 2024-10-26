package com.mks.learn.concept.abtract;

public abstract class AbstractEmployee {

    public int a = 10;

    public AbstractEmployee() {
        System.out.println("Supper Class Defualt Constructor");
    }

    public void getEmplInfo() {
        System.out.println("Supper->getEmpsInfo Method");
    }

    public abstract void createEmp() throws Exception;

    protected abstract void createEmp1() throws Exception;
    final public void getFinalEmp() {
        System.out.println("Supper->getFinalEmp Method");
    }
}
