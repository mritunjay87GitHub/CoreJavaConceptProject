package com.mks.learn.concept.poc;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 *
 *
 *         Concurrent Modification: Concurrent Modification in programming means
 *         to modify an object concurrently when another task is already running
 *         over it. For example, in Java to modify a collection when another
 *         thread is iterating over it. Some Iterator implementations (including
 *         those of all the general purpose collection implementations provided
 *         by the JRE) may choose to throw ConcurrentModificationException if
 *         this behavior is detected.
 *
 *         Fail Fast And Fail Safe Iterators in Java
 *
 *         Iterators in java are used to iterate over the Collection
 *         objects.Fail-Fast iterators immediately throw
 *         ConcurrentModificationException if there is structural modification
 *         of the collection. Structural modification means adding, removing or
 *         updating any element from collection while a thread is iterating over
 *         that collection. Iterator on ArrayList, HashMap classes are some
 *         examples of fail-fast Iterator.
 *
 *         Fail-Safe iterators don�t throw any exceptions if a collection is
 *         structurally modified while iterating over it. This is because, they
 *         operate on the clone of the collection, not on the original
 *         collection and that�s why they are called fail-safe iterators.
 *         Iterator on CopyOnWriteArrayList, ConcurrentHashMap classes are
 *         examples of fail-safe Iterator.
 *
 *
 *
 *
 *
 *         How Fail Fast Iterator works ?
 *
 *         To know whether the collection is structurally modified or not,
 *         fail-fast iterators use an internal flag called <b>modCount<b> which is
 *         updated each time a collection is modified.Fail-fast iterators checks
 *         the modCount flag whenever it gets the next value (i.e. using next()
 *         method), and if it finds that the modCount has been modified after
 *         this iterator has been created, it throws
 *         ConcurrentModificationException.
 *
 */
public class FailFastFailSafeDemo {
    public static void main(String []args) {
        System.out.println("FailFastFailSafeDemo...");

        int key = 4;
        switch (key) {
            case 1:
                failFastArrayList();
                break;
            case 2:
                failSafeArrayList();
                break;
            case 3:
                failFastArrayMap();
                break;
            case 4:
                failSafeArrayMap();
                break;
        }
    }

    private static void failFastArrayList() {
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);

        Iterator<Integer> iterator = list.iterator();

        while (iterator.hasNext()) {
            if (iterator.next() == 2) {
                /**
                 * It will not throw Exception
                 */
                iterator.remove();
            }
        }
        iterator =list.iterator();
        while (iterator.hasNext()) {
            if (iterator.next() == 3) {
                /**
                 * It will  throw ConcurrentModificationException
                 */
                list.remove(3);
            }
        }
    }
    private static void failSafeArrayList() {

        /**
         * CopyOnWriteArrayList is fail safe and it will not throwConcurrentModificationException
         */
        CopyOnWriteArrayList<Integer> list = new CopyOnWriteArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        System.out.println("Hashcode1==="+list.hashCode());
        Iterator<Integer> iterator = list.iterator();


        while (iterator.hasNext()) {
            if (iterator.next() == 3) {
                /**
                 * This will not print hence it will create separate copy on object
                 */
               list.remove(3);
               list.add(6);
            }
        }
        System.out.println("Hashcode2==="+list.hashCode());
    }

    public static void failFastArrayMap() {
        Map<String , String > map = new HashMap<>();

        map.put("A","AAA");
        map.put("B","BBB");
        map.put("C","CCC");
        map.put("D","DDD");
        map.put("E","EEE");

        Iterator iterator = map.keySet().iterator();

        while (iterator.hasNext()) {
            if (iterator.next() == "B") {
                /**
                 * It will  throw ConcurrentModificationException
                 */
                map.put("F","FF");
            }
        }
    }

    public static void failSafeArrayMap() {
        /**
         * ConcurrentHashMap is fail safe and it will not throwConcurrentModificationException
         */
        ConcurrentMap<String , String > map = new ConcurrentHashMap<>();

        map.put("A","AAA");
        map.put("B","BBB");
        map.put("C","CCC");
        map.put("D","DDD");
        map.put("E","EEE");

        Iterator iterator = map.keySet().iterator();

        while (iterator.hasNext()) {
            if (iterator.next() == "B") {
                /**
                 * This will not throw concurrentModificationException since it will create separate copy on object
                 */
                map.put("F","FF");
            }
        }
    }
}
