package com.mks.learn.concept.javautils.list;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class ArrayListAPIDemo {
    public static void main(String []args) {
        System.out.println("ArrayListAPIDemo...");

        List<String> list = Arrays.asList("Mks","Kumar","Singh");

        int key = 1;

        switch (key) {
            case 1:
                listCompare(list);
                break;
        }

        for (int i=0; i<=5; i++) {
            System.out.println(i);
        }
    }

    private static void listCompare(List<String> list) {
        String []strArr = {"Atishay","Singh","Chauhan"};
        List<String> newlist = Arrays.asList(strArr);

        System.out.println("listCompare==1==>"+list.contains("Kumar"));
        System.out.println("listCompare==2==>"+list.indexOf("Kumar"));
    }
    private static void iterate(List<String> list) {
        String []strArr = {"Atishay","Singh","Chauhan"};
        List<String> newlist = Arrays.asList(strArr);

        Iterator iterator = list.iterator();

        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

    }


}
