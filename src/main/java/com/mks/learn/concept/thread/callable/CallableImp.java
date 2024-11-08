package com.mks.learn.concept.thread.callable;

import java.util.Random;
import java.util.concurrent.Callable;

/**
 * Callable : Callable is a functional interface which is use for multi thread programming is
 * java. A Java Callable interface uses Generics, thus making it possible to return
 * any type of object. The Executor Framework gives a submit () method to execute Callable implementations
 * in a pool of threads.
 *
 * We can not run Callable interface by using java Thread class because Thread class
 * do not have such constructor to accept Callable interface instance.
 *
 * Features of Callable and Future Class
 * 1. Callable class is a SAM type interface and hence it can be implemented in the
 * lambda expression.
 *
 * 2. The callable class has just one method �call ()� that holds all the code needed
 * to execute asynchronously.
 *
 * 3. In a runnable interface environment, there was no possibility to return the result of the
 * computation or throw checked exception. Whereas with Callable returning a value and throwing
 * a checked exception is available.
 *
 * 4. Get () method of Future class can be used to retrieve results once the computation is done.
 * Users can also check if computation is finished or not by using done () method.
 *
 * 5. Canceling the computation by using future.cancel () method is also a boon in some
 * applications.
 *
 * 6. Get () is called a blocking call and it continues to block until the computation is completed.
 *
 *
 */
public class CallableImp implements Callable<Integer> {

    @Override
    public Integer call() throws Exception {
        //RandomIntsS random = new Random();
        Integer num = 6;
        /**
         * To simulate a heavy computation we delay the thread for some
         * random times.
         */
        Thread.sleep(num*1000);

        System.out.println("Num=="+num);
        return num;
    }
}
