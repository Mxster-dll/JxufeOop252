package com.mxster.oopCourse.experiment8;

import java.util.ArrayList;
import java.util.Arrays;

public class Course {
    private String name;
    private ArrayList<Student> students = new ArrayList<>();
    private Faculty faculty;

    public Course(String name, Faculty faculty, Student... students) throws Exception {
        this.name = name;

        if (students.length < 5) {
            throw new Exception(String.format("[%s] 该课程的学生过少", name));
        }
        if (students.length > 60) {
            throw new Exception(String.format("[%s] 该课程的学生过多", name));
        }

        this.students = new ArrayList<>(Arrays.asList(students));
        for (Student student : students) {
            student.takeCourse(this);
        }

        this.faculty = faculty;
        faculty.teachCourse(this);
    }

    @Override
    public String toString() {
        return String.format("课程[名称: %s, 任课老师: %s, 学生共 %d 人]", name, faculty.getName(), students.size());
    }

    public String getName() {
        return name;
    }

    public ArrayList<Student> getStudents() {
        return students;
    }

    public Faculty getFaculty() {
        return faculty;
    }
}
