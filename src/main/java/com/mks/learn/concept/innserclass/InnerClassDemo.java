package com.mks.learn.concept.innserclass;

public class InnerClassDemo {

    static {
        System.out.println("InnerClassDemo static block");
    }

    {
        System.out.println("InnerClassDemo instance block");
    }

    int outerClassVar = 10;
    static int staticOuterClassVar = 20;

    public InnerClassDemo() {
        System.out.println("InnerClassDemo Constructor");
    }
    public static void main(String []args) {
        InnerClassDemo innerClassDemo = new InnerClassDemo();
        int key = 1;
        switch (key) {
            case 1:
                InnerClass innerClass = innerClassDemo.new InnerClass();
                InnerClassDemo.InnerClass innerClass1 = innerClassDemo.new InnerClass();
                break;
            case 2:
                StaticInnerClass staticInnerClass = new StaticInnerClass();
                InnerClassDemo.StaticInnerClass staticInnerClass1 = new StaticInnerClass();
                StaticInnerClass staticInnerClass2 = new InnerClassDemo.StaticInnerClass();
                InnerClassDemo.StaticInnerClass staticInnerClass3 = new InnerClassDemo.StaticInnerClass();
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            default:
                throw new IllegalStateException("Unexpected value: " + key);
        }

    }

    private class InnerClass extends InnerClassDemo{

        {
            System.out.println("InnerClass Instance Block");
        }

        public InnerClass() {
            System.out.println("InnerClass Constructor");
        }
    }

    private class InstanceInnerClass {

        /**
         * We can not create static variable , block and method in non static innser class.
         */
        /*
        static int a =10;

        static {

        }
        static void display() {

        }
        */

        {
            System.out.println("InstanceInnerClass Instance Block");
        }

        public InstanceInnerClass() {
            System.out.println("InstanceInnerClass Constructor");
        }
    }

    private static class StaticInnerClass {

        static int a =10;

        static {

        }
        static void display() {

        }

        static {
            System.out.println("StaticInnerClass Static Block");
        }

        {
            System.out.println("StaticInnerClass Instance Block");
        }

        public StaticInnerClass() {
            System.out.println("StaticInnerClass Constructor");
        }
    }

    private class ChildInstanceInnerClass extends ParentInstanceInnerClass{


        {
            System.out.println("ChildInstanceInnerClass Instance Block");
        }

        public ChildInstanceInnerClass() {
            System.out.println("ChildInstanceInnerClass Constructor");
        }
    }

    private class ParentInstanceInnerClass  {

        {
            System.out.println("ParentInstanceInnerClass Instance Block");
        }

        public ParentInstanceInnerClass() {
            System.out.println("ChildInstanceInnerClass Constructor");
        }
    }

    private static class ChildStaticInnerClass {

        static {
            System.out.println("ChildStaticInnerClass Static Block");
        }

        {
            System.out.println("ChildStaticInnerClass Instance Block");
        }

        public ChildStaticInnerClass() {
            System.out.println("ChildStaticInnerClass Constructor");
        }
    }

    private static class ParentStaticInnerClass {

        static {
            System.out.println("ParentStaticInnerClass Static Block");
        }

        {
            System.out.println("ParentStaticInnerClass Instance Block");
        }

        public ParentStaticInnerClass() {
            System.out.println("ParentStaticInnerClass Constructor");
        }
    }
}
