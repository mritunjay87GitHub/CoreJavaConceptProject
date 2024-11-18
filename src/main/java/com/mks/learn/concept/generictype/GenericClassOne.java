package com.mks.learn.concept.generictype;

/**
 * Only Gerneric class can implements generic interface.
 * Normal class cannot implements generic interface
 * @param <T>
 */
public class GenericClassOne<T> implements GenericInterface<T>{
    private T t;

    public T getT() {
        return t;
    }

    public void setT(T t) {
        this.t = t;
    }

    @Override
    public <T1> T1 get(T1 t1) {
        return t1;
    }

    @Override
    public <T1> T1 display(T1 t2) {
        return t2;
    }
}
