package com.mks.learn.concept.immutable;

import java.time.LocalDate;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class ImmutableDemo {

    public static void main(String[] args) {
        Map<String, String> map = new HashMap<String, String>();
        map.put("cs","Computer Science");
        map.put("ec","Electronic Comunication");
        map.put("ee","Electronic and Electrical");
        map.put("me","Mechanical");

        EmployeeImmutable employeeImmutable = new EmployeeImmutable(100,"mritunjay", map, new Date(), LocalDate.now());

        Date d = employeeImmutable.getDob();

        System.out.println("d1=="+employeeImmutable.getDob());
        System.out.println("map1=="+employeeImmutable.getSubjectMarks());

        employeeImmutable.getDob().setTime(10000);
        employeeImmutable.getSubjectMarks().put("cv","Civil");

        System.out.println("d2=="+employeeImmutable.getDob());
        System.out.println("map2=="+employeeImmutable.getSubjectMarks());

    }
}
