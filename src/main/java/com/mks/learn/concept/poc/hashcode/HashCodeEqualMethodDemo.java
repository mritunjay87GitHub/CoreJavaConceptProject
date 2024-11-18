package com.mks.learn.concept.poc.hashcode;

import java.util.HashMap;
import java.util.Objects;

/**
 * Relation between hashcode and equal
 *
 * If 2 object are equal then object must have same hashcode .
 *
 * If 2 object have same hashcode it does not mean both object are equal.
 *
 * Overriding equal() method alone will make our business fail with hashing data structure.
 * Like Hashset, Hashmap and Hashtable
 *
 * Overriding hashcode() method alone does not force java to ignore memory address when comparing two object.
 */
public class HashCodeEqualMethodDemo {

    private String color;

    public HashCodeEqualMethodDemo(String color) {
        this.color = color;
    }

    @Override
    public boolean equals(Object object) {

        if (object == null) {
            return false;
        }

        if (!(object instanceof HashCodeEqualMethodDemo)) {
            return false;
        }

        if (this == object) {
            return true;
        }

        HashCodeEqualMethodDemo hashCodeEqualMethodDemo = (HashCodeEqualMethodDemo) object;
        return this.color.equals(hashCodeEqualMethodDemo.color);
    }

    @Override
    public int hashCode() {
        return this.color.hashCode();
    }

    public static void main(String []args) {

        HashCodeEqualMethodDemo codeEqualMethodDemo1 = new HashCodeEqualMethodDemo("orange");
        HashCodeEqualMethodDemo codeEqualMethodDemo2 = new HashCodeEqualMethodDemo("red");

        HashMap<HashCodeEqualMethodDemo, Integer> map = new HashMap<>();
        map.put(codeEqualMethodDemo1,10);
        map.put(codeEqualMethodDemo2,20);
        System.out.println(map.get(codeEqualMethodDemo1));
    }
}
