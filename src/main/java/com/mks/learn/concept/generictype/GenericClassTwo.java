package com.mks.learn.concept.generictype;

public class GenericClassTwo<id, name, emailid, phone> {

    private id id;
    private name name;
    private emailid emailid;
    private phone phone;

    public id getId() {
        return id;
    }

    public void setId(id id) {
        this.id = id;
    }

    public name getName() {
        return name;
    }

    public void setName(name name) {
        this.name = name;
    }

    public emailid getEmailid() {
        return emailid;
    }

    public void setEmailid(emailid emailid) {
        this.emailid = emailid;
    }

    public phone getPhone() {
        return phone;
    }

    public void setPhone(phone phone) {
        this.phone = phone;
    }
}
