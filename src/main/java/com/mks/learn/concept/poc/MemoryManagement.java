package com.mks.learn.concept.poc;
/**
 *
 * @author Mritunjay
 *http://javaconceptoftheday.com/garbage-collection-finalize-method-java/
 */
public class MemoryManagement {
    int i = 50;

    @Override
    protected void finalize() throws Throwable {
       System.out.println("Free all resource here");
    }

    public static void main(String []args) throws Throwable {
        System.out.println("Start...");

        MemoryManagement memoryManagement1 = new MemoryManagement();
        MemoryManagement memoryManagement2 = new MemoryManagement();

        /**
         * Now both object pointing to same object memory
         *
         * An object earlier referred by memoryManagement1 will become abandoned
         */
        memoryManagement1 = memoryManagement2;

        /**
         * Making finalize() method to execute forecefully
         */

        Runtime.getRuntime().runFinalization();
        /**
         * Calling garbage collector thread expliciltly
         */
        System.gc();

        memoryManagement1.finalize();

        System.out.println("Resource cleaning done !");

    }
}
