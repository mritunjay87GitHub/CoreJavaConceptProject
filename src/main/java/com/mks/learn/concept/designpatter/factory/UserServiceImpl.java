package com.mks.learn.concept.designpatter.factory;

public class UserServiceImpl implements ClientService {
    @Override
    public String addClientAttribute(Object object) {
        System.out.println("Create User");
        return "Failed";
    }
}