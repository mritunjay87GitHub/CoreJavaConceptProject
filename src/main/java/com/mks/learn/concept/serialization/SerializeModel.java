package com.mks.learn.concept.serialization;

import java.io.Serializable;
/**
 * The serialization runtime associates with each serializable class a version
 * number, called a serialVersionUID, which is used during deserialization to
 * verify that the sender and receiver of a serialized object have loaded
 * classes for that object that are compatible with respect to serialization.
 * If the receiver has loaded a class for the object that has a different
 * serialVersionUID than that of the corresponding sender's class, then
 * deserialization will result in an {@link InvalidClassException}.  A
 * serializable class can declare its own serialVersionUID explicitly by
 * declaring a field named <code>"serialVersionUID"</code> that must be static,
 * final, and of type <code>long</code>:
 *
 * <PRE>
 * ANY-ACCESS-MODIFIER static final long serialVersionUID = 42L;
 * </PRE>
 *
 * If a serializable class does not explicitly declare a serialVersionUID, then
 * the serialization runtime will calculate a default serialVersionUID value
 * for that class based on various aspects of the class, as described in the
 * Java(TM) Object Serialization Specification.  However, it is <em>strongly
 * recommended</em> that all serializable classes explicitly declare
 * serialVersionUID values, since the default serialVersionUID computation is
 * highly sensitive to class details that may vary depending on compiler
 * implementations, and can thus result in unexpected
 * <code>InvalidClassException</code>s during deserialization.  Therefore, to
 * guarantee a consistent serialVersionUID value across different java compiler
 * implementations, a serializable class must declare an explicit
 * serialVersionUID value.  It is also strongly advised that explicit
 * serialVersionUID declarations use the <code>private</code> modifier where
 * possible, since such declarations apply only to the immediately declaring
 * class--serialVersionUID fields are not useful as inherited members. Array
 * classes cannot declare an explicit serialVersionUID, so they always have
 * the default computed value, but the requirement for matching
 * serialVersionUID values is waived for array classes.
 */
public class SerializeModel implements Serializable {
    private static final long serialVersionUID = -5946545210766714811L;
    private String name;
    /**
     * A variable defined with static keyword is not serialized during
     * serialization process.This variable will be loaded with current
     * value defined in the class during deserialization.
     *
     * Result : Not Serialize
     * Cause : While serializing , We have put age as 32 ,Then reset Age = 50.Then
     * also we are expecting age is 32 after de serialization but we are getting age
     * as 50 . Hence it have not serialized.
     */
    public static int age;
    /*
     *  A variable defined with transient keyword is not serialized during
     *  serialization process.This variable will be initialized with default
     *  value during deserialization. (e.g: for objects it is null,
     *  for int it is 0).
     *
     *  Result : Not Serialize
     */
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
