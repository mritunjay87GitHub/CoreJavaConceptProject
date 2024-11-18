package com.mks.learn.concept.javautils.set;

import java.util.HashSet;
import java.util.Set;

public class SetDemo {
    public static void main(String []args) {
        System.out.println("SetDemo...");

        Set<Integer> set = new HashSet<>();
        set.add(1);
        set.add(5);
        set.add(5);
        set.add(2);
        set.add(4);
        set.add(4);
        set.add(3);
        set.add(null);
        set.add(null);

        System.out.println(set);

        System.out.println(set.remove(null));

        System.out.println(set);

    }


}
