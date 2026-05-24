package com.mxster.oopCourse.homework10;

public class PersonTest {
    public static void main(String[] args) {
        Person person = new Person("张三",
                "江西",
                "123456789",
                "123456789@qq.com");
        System.out.println(person);

        Student student = new Student("张三",
                "江西",
                "123456789",
                "123456789@qq.com",
                Student.FRESHMAN);
        System.out.println(student);

        Employee employee = new Employee("张三",
                "江西",
                "123456789",
                "123456789@qq.com",
                "001",
                5000,
                new MyDate(2026, 1, 10));
        System.out.println(employee);

        Faculty faculty = new Faculty("张三",
                "江西",
                "123456789",
                "123456789@qq.com",
                "数学组",
                5000,
                new MyDate(2026, 1, 10),
                "09:00-18:00",
                "正高级");
        System.out.println(faculty);

        Staff staff = new Staff(
                "张三",
                "江西",
                "123456789",
                "123456789@qq.com",
                "教务处",
                5000,
                new MyDate(2026, 1, 10),
                "系主任");
        System.out.println(staff);
    }
}
