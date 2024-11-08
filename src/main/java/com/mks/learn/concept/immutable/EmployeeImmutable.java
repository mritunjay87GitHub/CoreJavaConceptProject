package com.mks.learn.concept.immutable;

import java.time.LocalDate;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * Benefit of immutable classes
 *
 * 1. Simple to construct, Test and Use.
 * 2. Automatically Thread-Safe and no synchronization issues
 * 3. Do not need any copy constructor
 * 4. Do not need an implementation of clone.
 * 5. Allow hashcode to use lazy initialization and to cache its return value.
 * 6. Do not need to be defensively when used as field.
 * 7. Make good Map keys and set elements
 * 8. Always have failure automatically
 *   if an immutable object throws an exception , its never left in an undesirable
 *   or indeterminate state
 */
public final class EmployeeImmutable {

    final private int empId;
    final private String name;
    final private Map<String, String> subjectMarks;
    final private Date dob;
    final private LocalDate create;

    public EmployeeImmutable(int empId, String name, Map<String, String> subjectMarks, Date dob, LocalDate create) {
        this.empId = empId;
        this.name = name;
        this.subjectMarks = new HashMap<String, String>(subjectMarks);
        this.dob = new Date(dob.getTime());
        this.create = create;
    }

    public int getEmpId() {
        return empId;
    }

    public String getName() {
        return name;
    }

    public Map<String, String> getSubjectMarks() {
        return new HashMap<String, String>(subjectMarks);
    }

    public Date getDob() {
        return new Date(dob.getTime());
    }

    public LocalDate getCreate() {
        return create;
    }
}
