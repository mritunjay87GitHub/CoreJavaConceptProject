package com.mks.learn.concept.javautils.map;

import java.util.Arrays;

public class CustomHashMap<K,V> {

    private Entry<K,V> []table;
    private int capacity = 4;

    static class Entry<K,V> {
        K key;
        V value;
        private Entry<K,V> next;

        public Entry(K key, V value, Entry<K, V> next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }

        @Override
        public String toString() {
            return "Entry{" +
                    "key=" + key +
                    ", value=" + value +
                    ", next=" + next +
                    '}';
        }
    }

    public CustomHashMap() {
        table = new Entry[4];
    }

    /**
     * To put the data to customMap
     * @param key
     * @param value
     */
    public void put(K key, V value) {
        /**
         * Does not allow to store null value
         */
        if (key == null) {
            return;
        }

        /**
         * Calculating the hash code of the key.
         */
        int hash = hash(key);
        Entry<K,V> newEntry = new Entry<>(key,value,null);

        if (table[hash] == null) {
            table[hash] = newEntry;
        } else {
            Entry<K,V> previous = null;
            Entry<K,V> current = table[hash];

            while (current != null) { // loop through until we will reach the last entry of the bucket.
                if (current.key.equals(key)) {
                    newEntry.next = current.next;
                    if (previous == null) {
                        table[hash] = newEntry;
                        return;
                    } else {
                        previous.next = newEntry;
                        return;
                    }
                }
                previous = current;
                current = current.next;
            }
            previous.next = newEntry;
        }

    }

    /**
     * Method return value corresponding to key.
     * @param key
     * @return
     */
    public V get(K key) {
        int hash = hash(key);

        if (table[hash] == null) {
            return null;
        }

        Entry<K,V> temp = table[hash];

        while (temp != null ) {
            if (temp.key.equals(key)) {
                return temp.value;
            }
            temp = temp.next;
        }
        return null;
    }

    /**
     * Remove data from based key.
     * @param key
     * @return
     */
    public boolean remove(K key) {
        int hash = hash(key);

        if (table[hash] == null) {
            return false;
        } else {
            Entry<K,V> previous = null;
            Entry<K,V> current = table[hash];

            while (current != null) {
                if (current.key.equals(key)) {
                    if (previous == null) {
                        table[hash] = table[hash].next;
                    } else {
                        previous.next = current.next;
                        return true;
                    }
                }
                previous = current;
                current = current.next;
            }

        }
        return false;
    }

    public void display() {
        System.out.print("[");
        for (int i=0; i<capacity; i++) {
            if (table[i] != null) {
                Entry<K,V> entry = table[i];
                while (entry != null) {
                    System.out.print("{"+entry.key+"="+entry.value+"}" + " ");
                    entry = entry.next;
                }
            }
       }
        System.out.println("]");
    }

    /**
     * This method implements hashing functionality which help in finding
     * the appropriate bucket location to store and get the data.
     *
     * This is very important method and performance of the custom hash map is very much
     * depends on this method implementation.
     *
     * @param key
     * @return
     */
    private int hash(K key) {
        return Math.abs(key.hashCode()) % capacity;
    }

    @Override
    public String toString() {

        String data = "[";
        for (int i=0; i<capacity; i++) {
            if (table[i] != null) {
                Entry<K,V> entry = table[i];
                while (entry != null) {
                    data = data.concat("{"+entry.key+"="+entry.value+"}" + " ");
                    entry = entry.next;
                }
            }
        }
        data = data.concat("]");
        return data;
    }
}
