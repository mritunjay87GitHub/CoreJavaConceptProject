package com.mks.learn.concept.designpatter.factory;

/**
 * Factory pattern is one of most used design pattern in Java.
 * This provides one of the best ways to create an object.
 * we create object without exposing the creation logic and
 *  refer to newly created object using a common interface.
 */

public class FactoryController {

    public static void main(String []args) {
        System.out.println("Factory Design Pattern...");

        Clients clients = new Clients();

        //ClientService clientService = clients.getInstance("USER");
        ClientService userImp = clients.getInstance(EnumUtils.USER);
        userImp.addClientAttribute(new Object());

        //ClientService orgImp = clients.getInstance("ORG");
        ClientService orgImp = clients.getInstance(EnumUtils.ORG);
        orgImp.addClientAttribute(new Object());

        //ClientService roleImpl = clients.getInstance("ROLE");
        ClientService roleImpl = clients.getInstance(EnumUtils.ROLE);
        roleImpl.addClientAttribute(new Object());
    }
}
