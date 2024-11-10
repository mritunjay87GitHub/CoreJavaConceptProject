package com.mks.learn.concept.thread.sync;

public class SyncronizedDemo {

    /**
     * We can not synchronized but block of constructor can be synchronized
     */
    public SyncronizedDemo() {
        synchronized ("") {

        }
    }

    /**
     * We can not synchronized constructor
     * @param //name
     */
   // public synchronized SyncronizedDemo(String name) {}
    public static void main(String []args) {

        display("Mritunjay");
        display("Mritunjay","Kumar");

        SyncronizedDemo syncronizedDemo =  new SyncronizedDemo();

        syncronizedDemo.message("Hello...");
        syncronizedDemo.message("Hello...","mks@gmail.com");
    }

    /**
     * To synchronized a part of a method, we can use the lock of an arbitrary object
     * @param name
     *
     * its a class lavel block synchronization
     */
    public static void display(String name) {

        synchronized (name) {
            System.out.println(name);
            try {
                name.wait(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    /**
     * Since we have synchronized static method so it call class leve synchronization.
     * So this method will be thread safe at class lavel.
     * @param fName
     * @param lName
     */
    public synchronized static void display(String fName, String lName) {

        System.out.println(fName+ " " + lName);
    }

    /**
     * To synchronized a part of a method, we can use the lock of an arbitrary object
     * @param msg
     *
     * its a object lavel block synchronization
     */
    public void message(String msg) {

        synchronized (msg) {
            System.out.println(msg);
            try {
                msg.wait(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    /**
     * Since we have synchronized  method so it called object leve synchronization.
     * So this method will be thread safe at object lavel.
     * @param msg
     * @param sender
     */
    public synchronized void message(String msg, String sender) {

        System.out.println(msg+ " " + sender);
    }

}
