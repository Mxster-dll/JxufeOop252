package com.mxster.oopCourse.experiment8;

import java.util.ArrayList;

public class Faculty {
    private String name;
    private ArrayList<Course> courses = new ArrayList<>();

    public Faculty(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return String.format("教师[姓名: %s, 共任教%d门课程]", name, courses.size());
    }

    public String getName() {
        return name;
    }

    public ArrayList<Course> getCourses() {
        return courses;
    }

    public void teachCourse(Course course) throws Exception {
        if (courses.size() == 3)
            throw new Exception(
                    String.format("[%s] 该老师已经任教三门课程，不能任教更多", name));

        this.courses.add(course);
    }
}
