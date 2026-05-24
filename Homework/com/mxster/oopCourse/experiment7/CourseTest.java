package com.mxster.oopCourse.experiment7;

public class CourseTest {
    public static void main(String[] args) {
        Course course = new Course("Java");
        course.addStudent("张三");
        course.addStudent("李四");

        printStudents(course);

        course.dropStudent("张三");
        printStudents(course);
    }

    private static void printStudents(Course course) {
        System.out.println("课程的学员有：\n");

        var students = course.getStudents();
        for (var student : students) {
            System.out.println(student);
        }
    }
}
