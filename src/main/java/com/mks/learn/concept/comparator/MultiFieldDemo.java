package com.mks.learn.concept.comparator;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class MultiFieldDemo {
    public static void main(String[] args) {
/**
 * point 1 : Comparator can be used to sort Organization list or any array inorder any fields.
 *
 * Point 2: All the below comparator interface implementation has been called as anonymous class
 * implementation.
 *
 */
        int key = 2;

        switch (key) {
            case 1:

                //Comparing Organization on orgId field
                System.out.println(" Case 1:");
                List<Organization> orgList1 = orgComparator();
                Collections.sort(orgList1, new Comparator<Organization>() {
                    @Override
                    public int compare(Organization o1, Organization o2) {
                        return o1.getOrgId() - o2.getOrgId();
                    }
                });

                System.out.println("After Organization Sorting>>>>");
                System.out.println(orgList1);

                break;

                case 2:
                System.out.println(" Case 2:");
                List<Organization> orgList2 = orgComparator();

                Comparator<Organization> nameComparator = new Comparator<Organization>() {
                    @Override
                    public int compare(Organization o1, Organization o2) {
                        return o1.getName().compareTo(o2.getName());
                    }
                };

                Collections.sort(orgList2, nameComparator);

                System.out.println("After Organization Sorting>>>>");
                System.out.println(orgList2);

                break;
        }
    }

  // Helper method to create organization list
    private static List<Organization> orgComparator() {
        Organization org1 = new Organization(104, "mks");
        Organization org2 = new Organization(102, "aks");
        Organization org3 = new Organization(101, "kks");
        Organization org4 = new Organization(105, "amks");
        Organization org5 = new Organization(103, "mmks");

        List<Organization> orgList = Arrays.asList(org1, org2, org3, org4, org5);
        System.out.println("Before Organization Sorting>>>>");
        System.out.println(orgList);

        return orgList;
    }

}
