package com.mks.learn.concept.comparator;

import java.util.Comparator;

/**
 * Point 1: We may not want to change a class and make it comparable.
 * In such case, we can use comparator if we want to compare the object on certain
 * attributes/fields.
 *
 * Point 2: Its implements compare method which need two parameters.
 *
 * Point 3: No need to implements the comparator interface in same class in order to compare the
 * object. We can implement in different class also.
 * Like, We have done in "OrganizationComparator.java" for Organization.java class .
 *
 */
public class User implements Comparator<User> {

    private int userId;
    private  String name;

    public User() {
    }

    public User(int userId, String name) {
        this.userId = userId;
        this.name = name;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public int compare(User u1, User u2) {

        if (u1.getUserId() > u2.getUserId()) {
            return 1;
        } else if (u1.getUserId() < u2.getUserId()) {
            return -1;
        } else  {
            return 0;
        }
    }

    @Override
    public String toString() {
        return "User{" +
                "userId=" + userId +
                ", name='" + name + '\'' +
                '}';
    }
}

