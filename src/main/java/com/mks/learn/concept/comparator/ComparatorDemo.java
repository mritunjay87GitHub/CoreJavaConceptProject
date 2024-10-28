package com.mks.learn.concept.comparator;


import com.mks.learn.concept.comparable.Employee;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ComparatorDemo {

    public static void main(String []args) {
        int key = 1;

        switch (key) {
            case 1:
                empComparator();
                break;
            case 2:
                orgComparator();
                break;
        }
    }

    private static void empComparator() {

        User user1 = new User(104,"mks");
        User user2 = new User(102,"aks");
        User user3 = new User(101,"kks");
        User user4 = new User(105,"amks");
        User user5 = new User(103,"mmks");

        List<User> userList = Arrays.asList(user1, user2, user3, user4,user5);

        System.out.println("Before Users Sorting>>>>");
        System.out.println(userList);

        System.out.println("After Users Sorting>>>>");
        Collections.sort(userList, new User());
        System.out.println(userList);
    }

    private static void orgComparator() {
        Organization org1 = new Organization(104,"mks");
        Organization org2 = new Organization(102,"aks");
        Organization org3 = new Organization(101,"kks");
        Organization org4 = new Organization(105,"amks");
        Organization org5 = new Organization(103,"mmks");

        List<Organization>  orgList = Arrays.asList(org1, org2, org3, org4,org5);

        System.out.println("Before Organization Sorting>>>>");
        System.out.println(orgList);

        System.out.println("After Organization Sorting>>>>");
        Collections.sort(orgList, new OrganizationComparator());
        System.out.println(orgList);
    }
}
