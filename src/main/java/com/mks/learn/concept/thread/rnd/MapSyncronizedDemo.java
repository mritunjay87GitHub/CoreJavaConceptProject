package com.mks.learn.concept.thread.rnd;

import java.util.*;

public class MapSyncronizedDemo implements  Runnable {

    public static void main(String args[]) throws InterruptedException {
      Thread thread1 = new Thread(new MapSyncronizedDemo());
      Thread thread2 = new Thread(new MapSyncronizedDemo());

       //thread1.run();
       thread1.start();
      // thread1.join();

       thread2.start();
    }

    @Override
    public void run() {
        try {
            mapSyncronized();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    private void mapSyncronized() throws InterruptedException {

        Map<Integer, String> map = new HashMap<>();

        map.put(1,"Mks");
        map.put(2,"Aadhya");
        map.put(3,"Atishay");
        map.put(4,"Mahi");
        map.put(5,"mona");
        map.put(6,"Kuchi");
        map.put(7,"Rahul");
        map.put(8,"Ram");

        Map<Integer, String> syncMap = Collections.synchronizedMap(map);

        synchronized (syncMap) {
            Set set = map.entrySet();

            Iterator iterator = set.iterator();

            while (iterator.hasNext()) {
                Map.Entry<Integer, String> entry = (Map.Entry<Integer, String>) iterator.next();
                System.out.println(entry.getKey() + " : "+entry.getValue());
            }

            syncMap.wait(1000);
        }
    }
}
