package com.mks.learn.concept.intfdemo;

public class InterfaceControllerTwo implements  InterfaceThree{

    public static void main(String []args) throws CustomException {
        System.out.println("Start...");

        InterfaceThree interfaceThree = new InterfaceControllerTwo();
        //int b = interfaceThree.a; // Show Ambiguous error

        interfaceThree.methodOne();
    }

    @Override
    public void methodOne() throws CustomException {
        System.out.println("methodOne...");
    }

    @Override
    public void display() {
        System.out.println("display...");
    }
}
