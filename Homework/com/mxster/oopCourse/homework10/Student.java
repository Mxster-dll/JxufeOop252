package com.mxster.oopCourse.homework10;

public class Student extends Person {
    public static String FRESHMAN = "大一";
    public static String SOPHOMORE = "大二";
    public static String JUNIOR = "大三";
    public static String SENIOR = "大四";

    private String classState;

    public Student(String name, String address, String telephone, String email, String classState) {
        super(name, address, telephone, email);

        this.classState = classState;
    }

    @Override
    public String toString() {
        return "Student[" + name + "]";
    }
}
