package com.mks.learn.concept.intfdemo;

public interface InterfaceThree extends InterfaceOne, InterfaceTwo{
    //int a = 30;

    /**
     * We can not create static and instance block in interface.
     */
/*
    static {

    }

    {

    }
    */

    interface InnerInterface {
        public void innerIntfMethod();
    }

    class InnerClass {
        public void message() {
            System.out.println("InterfaceThree >>> InnerClass >>> message()");
        }

        public static void message(String msg) {
            System.out.println("InterfaceThree >>> InnerClass >>> message() : "+msg);
        }
    }

    class StaticInnerClass {
        public void message() {
            System.out.println("InterfaceThree >>> StaticInnerClass >>> message()");
        }

        public static void message(String msg) {
            System.out.println("InterfaceThree >>> StaticInnerClass >>> message() : "+msg);
        }
    }
}
