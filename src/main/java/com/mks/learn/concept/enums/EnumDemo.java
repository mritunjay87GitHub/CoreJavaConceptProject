package com.mks.learn.concept.enums;

public class EnumDemo {
    public static void main(String []args) {
        System.out.println("Start...");
        EnumUtils []enumUtilsArr = EnumUtils.values();
        for (EnumUtils enumUtils : enumUtilsArr) {
            System.out.println(enumUtils);
        }

        System.out.println("Get Display Name=="+EnumUtils.TUESDAY.getWeekdayName());
        System.out.println("Get Data=="+EnumUtils.getData("TUESDAY"));
        System.out.println("Get NAMe=="+EnumUtils.MONDAY.getWeekdayName());
    }


}
