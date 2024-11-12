package com.mks.learn.concept.designpatter.factory;

public class OrgServiceImp implements ClientService{
    @Override
    public String addClientAttribute(Object object) {
        System.out.println("Create Organization");
        return "Success";
    }
}
