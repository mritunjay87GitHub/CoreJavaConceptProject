package com.mks.learn.concept.designpatter.factory;

public class Clients {

    public ClientService getInstance(String attribute) {
        if (attribute.equals("ORG")) {
            return new OrgServiceImp();
        } else if (attribute.equals("USER")) {
            return new UserServiceImpl();
        } else if (attribute.equals("ROLE")) {
            return new RoleServiceImpl();
        }
        return null;
    }

    public ClientService getInstance(EnumUtils enumUtils) {
        if (enumUtils.getValue().equals(EnumUtils.ORG.getValue())) {
            return new OrgServiceImp();
        } else if (enumUtils.getValue().equals(EnumUtils.USER.getValue())) {
            return new UserServiceImpl();
        } else if (enumUtils.getValue().equals(EnumUtils.ROLE.getValue())) {
            return new RoleServiceImpl();
        }
        return null;
    }
}
