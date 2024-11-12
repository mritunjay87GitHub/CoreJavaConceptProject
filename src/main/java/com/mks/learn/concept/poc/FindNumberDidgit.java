package com.mks.learn.concept.poc;

public class FindNumberDidgit {
    public static void main(String []args) {
        System.out.println("findFirstDigit() Output : "+findFirstDigit(23653));
        System.out.println("findLasttDigit() Output : "+findLasttDigit(23653));
        System.out.println("findFirstDigitVal() Output : "+findFirstDigitVal(23653));
        System.out.println("numberCount() Output : "+numberCount(23653));

    }

    public static int findFirstDigit(int num) {
        while (num > 9) {
            num = num/10;
        }
        return num;
    }

    public static int findLasttDigit(int num) {
        return num%10;
    }

    public static int findFirstDigitVal(int num) {

        int multiple = 1;
        while (num > 9) {
            num = num/10;
            multiple = multiple * 10;
        }
        return num * multiple;
    }

    public static int numberCount(int num) {
        return (int)(Math.log10(num) + 1);
    }
}
