package com.mks.learn.concept.serialization;

import java.io.Serializable;

public class SerializeModel implements Serializable {
    private static final long serialVersionUID = -5946545210766714811L;
    private String name;
    public static int age;
    public transient long phoneNumber;
    public final int defaultSalary;

    public SerializeModel(String name, int age, long phoneNumber, int defaultSalary) {
        this.name = name;
        this.age = age;
        this.phoneNumber = phoneNumber;
        this.defaultSalary = defaultSalary;
    }

    public String getName() {
        return name;
    }

    public static int getAge() {
        return age;
    }

    public long getPhoneNumber() {
        return phoneNumber;
    }

    public int getDefaultSalary() {
        return defaultSalary;
    }
}
