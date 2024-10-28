package com.mks.learn.concept.comparator;

import java.util.Comparator;

public class Organization {

    private int orgId;
    private String name;
    private String department;

    public Organization(int orgId, String name) {
        this.orgId = orgId;
        this.name = name;
    }

    public Organization(int orgId, String name, String department) {
        this.orgId = orgId;
        this.name = name;
        this.department = department;
    }

    public int getOrgId() {
        return orgId;
    }

    public void setOrgId(int orgId) {
        this.orgId = orgId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public String toString() {
        return "Organization{" +
                "orgId=" + orgId +
                ", name='" + name + '\'' +
                '}';
    }

}
