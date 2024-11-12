package com.mks.learn.concept.designpatter.factory;

public class RoleServiceImpl implements ClientService {
    @Override
    public String addClientAttribute(Object object) {
        System.out.println("Create Role");
        return "Pending";
    }
}
