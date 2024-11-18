package com.mks.learn.concept.javautils.map;

public class CustomHashMapDemo {
    public static void main(String []args) {
        System.out.println("Start...");
        CustomHashMap<Integer,String> customHashMap = new CustomHashMap<>();
        customHashMap.put(1,"AA");
        customHashMap.put(2,"BB");
        customHashMap.put(3,"CC");
        customHashMap.put(4,"DD");

        customHashMap.display();

        System.out.println(customHashMap.get(2));
        System.out.println(customHashMap.remove(2));

        customHashMap.put(5,"EE");

        customHashMap.display();

        System.out.println(customHashMap);

    }


}
