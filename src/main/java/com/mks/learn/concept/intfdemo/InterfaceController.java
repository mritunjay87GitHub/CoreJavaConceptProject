package com.mks.learn.concept.intfdemo;

public class InterfaceController implements InterfaceThree.InnerInterface{
    public static void main(String []args) {

        int key = 1;
        switch (key) {
            case 1 :
                InterfaceThree.InnerClass innerClass = new InterfaceThree.InnerClass();
                innerClass.message();
                InterfaceThree.InnerClass.message("Mritunjay");
                break;
            case 2 :
                InterfaceThree.InnerInterface innerInterface = new InterfaceController();
                innerInterface.innerIntfMethod();

                break;
            case 3 :
                InterfaceThree.StaticInnerClass.message("Atishay");
                break;
        }
    }

    @Override
    public void innerIntfMethod() {
        System.out.println("InterfaceController implements InterfaceThree.InnerInterface...");
    }
}
