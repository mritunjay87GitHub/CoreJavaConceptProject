package com.mks.learn.concept.executionflow;

public class ExecutionFlowController {
    public static void main(String []args) {

        System.out.println("************Creating Parent Object*************");
        Parent parent = new Parent();

        System.out.println("************Creating Child Object*************");
        Child child = new Child();

        System.out.println("************Creating Parent Child Object*************");
        Parent parentChild = new Child();

    }
}
