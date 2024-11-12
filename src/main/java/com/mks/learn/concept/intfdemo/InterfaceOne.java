package com.mks.learn.concept.intfdemo;

public interface InterfaceOne  {
    int a = 10;

    void methodOne() throws CustomException;

    /**
     *In Java 8, we can prove method implementation in interface using
     * default and static method modifier.
     * However we can not create private method in interface.
     * @throws CustomException
     */
    static void methodTwo() throws CustomException {
        System.out.println("InterfaceOne >> methodTwo");
    }

    /**
     * Before java 9 we can not create private method in interface.
     * @throws CustomException
     */
    private void methodThree() throws CustomException {
        System.out.println("InterfaceOne >> methodThree");
    }
}
