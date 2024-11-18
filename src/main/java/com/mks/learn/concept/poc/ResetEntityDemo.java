package com.mks.learn.concept.poc;

public class ResetEntityDemo {
    public static void main(String []args) {
        System.out.println("RefactionDemo...");

        EmployeeModel employeeModel = new EmployeeModel("100", "MKS", "mks@gmail.com");

        modifyValue(employeeModel.getName(), employeeModel.getEmailId());

        System.out.println(employeeModel);
    }

    private static void modifyValue(String name, String emailId) {
        name = "Jay";
        emailId = "jay@gmail.com";
    }
}
