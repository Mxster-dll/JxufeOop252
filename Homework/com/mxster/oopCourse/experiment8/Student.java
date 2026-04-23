package com.mxster.oopCourse.experiment8;

public class Student {
    private String name;
    private Course course;

    public Student(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return String.format("学生[姓名: %s, 所学课程: %s]", name,
                (course == null) ? "无" : course.getName());
    }

    public String getName() {
        return name;
    }

    public Course getCourse() {
        return course;
    }

    public void takeCourse(Course course) {
        this.course = course;
    }
}
