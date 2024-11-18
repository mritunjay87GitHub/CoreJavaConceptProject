package com.mks.learn.concept.generictype;

/**
 *      1. Generics are very useful and flexible feature of Java. Generics
 *  *         provide safe type casting to your coding. 2. Only generic classes can
 *  *         implement generic interfaces. Normal classes can�t implement generic
 *  *         interfaces. 3.A normal class can implement a generic interface if
 *  *         type parameter of generic interface is a wrapper class. For example,
 *  *         below implementation of GenericInterface is legal.
 *  *
 *  *         4.If we use generics in your code, we need not to perform explicit
 *  *         casting. Compiler performs strong type checking during compilation
 *  *         and hence removing the chances of occurring ClassCastException at run
 *  *         time
 * @param <T>
 */
public interface GenericInterface<T> {
    public <T> T get(T t);
    public <T> T display(T t2);
}
