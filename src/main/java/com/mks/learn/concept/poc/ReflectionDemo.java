package com.mks.learn.concept.poc;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class ReflectionDemo {
    public static void main(String []args) {
        System.out.println("RefactionDemo...");

        EmployeeModel employeeModel = new EmployeeModel("100","MKS","mks@gmail.com");

        Class aClass = employeeModel.getClass();

        Method []methods = aClass.getMethods();

        for (Method method : methods) {
            if (method.getName().contains("get") && method.getReturnType().toString().contains("String")) {
                try {
                    System.out.println(method.invoke(employeeModel));
                } catch (IllegalAccessException e) {
                    throw new RuntimeException(e);
                } catch (InvocationTargetException e) {
                    throw new RuntimeException(e);
                }
            }
        }

        Field fields[] = aClass.getDeclaredFields();

        for (Field field : fields) {
            field.setAccessible(true);
            try {
                if (field.get(employeeModel).toString().contains("*")) {
                    try {
                        field.set(employeeModel,"");
                    } catch (IllegalAccessException e) {
                        throw new RuntimeException(e);
                    }
                }
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            }
        }

    }


}
