package com.mks.learn.concept.javautils.map;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentHashMapDemo {
    public static void main(String []args) {
        System.out.println("Start...");

        Map<Integer,String> concurrentHashMap = new ConcurrentHashMap<>();

        concurrentHashMap.put(1,"AA");
        concurrentHashMap.put(2,"DD");
        concurrentHashMap.put(3,"CC");
        concurrentHashMap.put(4,"BB");

          Set<Map.Entry<Integer,String>> entrySet = concurrentHashMap.entrySet();
          Iterator iterator = entrySet.iterator();

          while (iterator.hasNext()) {
               Map.Entry<Integer,String> entry = (Map.Entry<Integer, String>) iterator.next();
               System.out.println(entry.getKey() + ":" +entry.getValue());
          }

          Iterator<Integer> itr = concurrentHashMap.keySet().iterator();

          while (itr.hasNext()) {
              System.out.println(itr.next());
          }


    }


}
