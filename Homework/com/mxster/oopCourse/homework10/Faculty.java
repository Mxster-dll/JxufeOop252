package com.mxster.oopCourse.homework10;

public class Faculty extends Employee {
    private String officeTime;
    private String level;

    public Faculty(String name, String address, String telephone, String email, String office, double salary,
            MyDate date, String officeTime, String level) {
        super(name, address, telephone, email, office, salary, date);

        this.officeTime = officeTime;
        this.level = level;
    }

    @Override
    public String toString() {
        return "Faculty[" + name + "]";
    }
}
