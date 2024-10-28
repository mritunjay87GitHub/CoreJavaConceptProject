package com.mks.learn.concept.comparator;

import java.util.Comparator;

public class OrganizationComparator implements Comparator<Organization> {


    @Override
    public int compare(Organization o1, Organization o2) {

        if (o1.getOrgId() > o2.getOrgId()) {
            return 1;
        } else if (o1.getOrgId() < o2.getOrgId()) {
            return -1;
        } else  {
            return 0;
        }
    }
}
