package com.mks.learn.concept.enums;

public enum EnumUtils {
    SUNDAY("Sunday"),
    MONDAY("Monday"),
    TUESDAY("Tuesday"),
    WEDNESDAY("Wednesday"),
    THURSDAY("Thursday"),
    FRIDAY("Friday"),
    SATURDAY("Saturday");

    private String weekdayName;

    EnumUtils(String weekdayName) {
        this.weekdayName = weekdayName;
    }

    public String getWeekdayName() {
        return weekdayName;
    }

    public static String getData(String enumKey) {
        for (EnumUtils enumUtils: EnumUtils.values()) {
            if (enumUtils.toString().equalsIgnoreCase(enumKey)) {
                return enumUtils.weekdayName;
            }
        }
        return "Sorry!";
    }
}
