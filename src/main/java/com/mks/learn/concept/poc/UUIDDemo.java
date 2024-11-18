package com.mks.learn.concept.poc;

import java.security.SecureRandom;
import java.util.Random;
import java.util.UUID;

public class UUIDDemo {
    public static void main(String []args) {
        System.out.println(UUID.randomUUID());
        System.out.println(UUID.randomUUID().getLeastSignificantBits());
        System.out.println(UUID.randomUUID().getMostSignificantBits());
        System.out.println(UUID.randomUUID().variant());

        Random random = new Random();

        System.out.println("==="+random.nextInt());
        System.out.println("==="+random.nextInt(999));
        System.out.println("==="+random.nextFloat());

        SecureRandom sr = new SecureRandom();
       // SecureRandom sr = new SecureRandom("SHA1PRNG");

        System.out.println("SR="+sr.nextInt(10));

    }


}
