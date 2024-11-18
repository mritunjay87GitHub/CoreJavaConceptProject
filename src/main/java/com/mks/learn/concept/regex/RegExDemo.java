package com.mks.learn.concept.regex;

import java.util.regex.Pattern;

public class RegExDemo {
    public static void main(String []args) {
        int key = 2;
        switch (key) {
            case 1:
                System.out.println("123==="+isNumber("123"));
                System.out.println("-123==="+isNumber("-123"));
                System.out.println("23.6==="+isNumber("-23.6"));
                System.out.println("abc==="+isNumber("abc"));
                System.out.println("42.2d==="+isNumber("42.2"));
                break;
            case 2:
                System.out.println("Is Valid Str==="+isValidString("a12_#"));
                break;
        }

    }

    public static boolean isNumber(String str) {
        return (str != null) && str.matches("[-+]?\\d*\\.?\\d+");
    }

    public static boolean isValidString(String input) {
        String regEx = "^([a-zA-Z_$][a-zA-Z\\d_$]*)$";
        Pattern pattern = Pattern.compile(regEx);
        return pattern.matcher(input).matches();
    }
}
