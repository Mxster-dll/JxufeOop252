package com.mxster.oopCourse.experiment8;

public class ImsTest {
    public static void main(String[] args) throws Exception {
        Student zhanSan = new Student("张三");
        Student liSi = new Student("李四");
        Student wuLiu = new Student("王五");
        Student zhaoLiu = new Student("赵六");
        Student sunQi = new Student("孙七");

        Faculty maLiu = new Faculty("马六");

        Course java = new Course("Java", maLiu, zhanSan, liSi, wuLiu, zhaoLiu, sunQi);
        Course c = new Course("Java", maLiu, zhanSan, liSi, wuLiu, zhaoLiu, sunQi);

        System.out.println(maLiu.getCourses());

        System.out.println(java);
        System.out.println(java.getFaculty());
        System.out.println(c.getStudents());
    }
}
