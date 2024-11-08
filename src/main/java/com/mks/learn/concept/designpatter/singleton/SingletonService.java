package com.mks.learn.concept.designpatter.singleton;

import java.io.ObjectStreamException;

public class SingletonService {

    /**
     * 1. Initialize INSTANCE = null , for lazy initialization.
     * 2. We have declared INSTANCE as volatile so that every thread see
     * the updated value for INSTANCE.
     */
    private volatile static SingletonService INSTANCE = null;

    private SingletonService() {

    }

    /**
     * Creating static method to get instance every time
     * with double check locking.
     * and also apply synchronized so that two thread can not create two different object.
     * @return
     */
    public  static SingletonService getInstance() {
        if (INSTANCE == null) {
            synchronized (SingletonService.class) {
                if (INSTANCE == null) {
                    INSTANCE = new SingletonService();
                }
            }
        }
        return INSTANCE;
    }

    protected Object readResolve() throws ObjectStreamException {
        return INSTANCE;
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return INSTANCE;
    }
}
