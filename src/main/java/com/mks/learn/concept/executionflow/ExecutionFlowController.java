package com.mks.learn.concept.executionflow;

public class ExecutionFlowController {
    public static void main(String[] args) {

        int key = 4;

        switch (key) {
            case 1:
                System.out.println("************Creating Parent Object*************");
                Parent parent = new Parent();
                break;
            case 2:
                System.out.println("************Creating Child Object*************");
                Child child = new Child();
                break;
            case 3:
                System.out.println("************Creating Child Object with Parent Reference*************");
                Parent parentChild = new Child();
                break;

                case 4:
                System.out.println("************Creating Parent & Child Object*************");
                Parent parent1 = new Parent();
                Parent parentChild2 = new Child();
                break;
        }
   }
}
