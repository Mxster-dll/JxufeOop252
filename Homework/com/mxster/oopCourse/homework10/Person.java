package com.mxster.oopCourse.homework10;

public class Person {
    protected String name;
    protected String address;
    protected String telephone;
    protected String email;

    public Person(String name, String address, String telephone, String email) {
        this.name = name;
        this.address = address;
        this.telephone = telephone;
        this.email = email;
    }

    @Override
    public String toString() {
        return "Person[" + name + "]";
    }
}
