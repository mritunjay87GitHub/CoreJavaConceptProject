package com.mks.learn.concept.generictype;

public class GenericController {
    public static void main(String []args) {
        System.out.println("GenericController...");

        GenericClassOne<String> genericObj = new GenericClassOne<String>();

        genericObj.setT("Mritunjay");

        String data = genericObj.getT();

        GenericInterface<Integer> genericObj1 = new GenericClassOne<Integer>();

        int  i = genericObj1.get(1);
        int  j = genericObj1.display(2);

        GenericClassTwo<Integer, String, String , Long> stringGenericClassTwo = new GenericClassTwo<Integer, String, String, Long>();

        stringGenericClassTwo.setId(100);
        stringGenericClassTwo.setName("Mritunjay");
        stringGenericClassTwo.setEmailid("mks@gmail.com");
        stringGenericClassTwo.setPhone(9876543210l);
    }
}
