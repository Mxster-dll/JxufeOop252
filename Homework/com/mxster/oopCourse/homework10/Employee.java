package com.mxster.oopCourse.homework10;

public class Employee extends Person {
    protected String office;
    protected double salary;
    protected MyDate date;

    public Employee(String name, String address, String telephone, String email, String office, double salary,
            MyDate date) {
        super(name, address, telephone, email);

        this.office = office;
        this.salary = salary;
        this.date = date;
    }

    @Override
    public String toString() {
        return "Employee[" + name + "]";
    }
}