package com.mks.learn.concept.stringpoc;

import java.util.Arrays;
import java.util.List;
import java.util.StringJoiner;

public class StringJoinerDemo {
    public static void main(String []args) {
        System.out.println("StringJoinerDemo...");

        List<String> list = Arrays.asList("Mritunjay","Mona","Atishay","Aadhya");

        StringJoiner stringJoiner = new StringJoiner(",");

        System.out.println(stringJoiner.setEmptyValue("stringJoiner is empty"));

        stringJoiner.add(list.get(0));
        stringJoiner.add(list.get(2));

        System.out.println(stringJoiner);

        StringJoiner stringJoiner2 = new StringJoiner(":");
        stringJoiner2.add(list.get(1)).add(list.get(3));

        System.out.println(stringJoiner2);

        System.out.println(stringJoiner2.toString());
        System.out.println(stringJoiner2.length());

    }


}
