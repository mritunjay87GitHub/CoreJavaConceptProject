package com.mks.learn.concept.stringpoc;

public class StringPocDemo {
    public static void main(String []args) {
        System.out.println("StringPocDemo...");

        String s1 = new String("MRITUNJAY");

        /**
         * s2 refer to Object in String Constant Pool(SCP) area.
         */
        String s2 = s1.intern();

        System.out.println("s1 hashcodde=="+s1.hashCode());
        System.out.println("s2 hashcodde=="+s2.hashCode());
        /**
         * Comparing memory location
         * s1 is in Heap
         * s2 is in SCP
         */
        System.out.println("S1==s2 : "+(s1==s2));
        System.out.println("S1 eqaul s2 : "+(s1.equals(s2)));

        /**
         * s3 refer to object in the SCP area.
         */
        String s3 = "MRITUNJAY";

        System.out.println("SOP 1"+s2 == s3);

        String s4 = new String("MRITUNJAY").intern();

        System.out.println("SOP 2 : "+s2 == s3);

        String nextSeqStr = String.format("%06d",1);

        System.out.println("nextSeqStr=="+nextSeqStr);

        System.out.println("Fomate 2=="+String.format("%s%s%-5s%-5s%126s","D","00001","SN","KA",""));
        System.out.println("Fomate 3=="+String.format("%s%s%-5s%-5s%-15s%126s","D","00001","SN","UK","MKS",""));

    }


}
