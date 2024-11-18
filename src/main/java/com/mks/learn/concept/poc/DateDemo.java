package com.mks.learn.concept.poc;

import java.text.ParseException;
import java.text.SimpleDateFormat;

public class DateDemo {
    public static void main(String []args) throws ParseException {
        System.out.println("DateDemo...");

        //SimpleDateFormat dateFormat = new SimpleDateFormat("yyyyMMdd");
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String strDate = "2017-10-25 13:04:39";
       // String strDate = "2017-10-10 13:04:39";
        dateFormat.setLenient(false);

        /**
         * We need to throws ParseException.
         */
        System.out.println("Formatted date=="+dateFormat.parse(strDate));

    }


}
