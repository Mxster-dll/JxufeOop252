package com.mxster.oopCourse.homework10;

public class Staff extends Employee {
    private String jobTitle;

    public Staff(String name, String address, String telephone, String email, String office, double salary,
            MyDate date, String jobTitle) {
        super(name, address, telephone, email, office, salary, date);

        this.jobTitle = jobTitle;
    }

    @Override
    public String toString() {
        return "Staff[" + name + "]";
    }
}
