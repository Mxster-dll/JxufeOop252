package com.mxster.oopCourse.experiment8;

public class ATest {
    public static void main(String[] args) {
        String[] names = { "张三", "李四", "王五" };

        Number[] chinese = { 88, 79, 92 };
        Number[] math = { 76, 23.5, 99 };
        String[] pe = { "A", "B", "C" };

        A.print('=', 30);
        System.out.printf("%15s\n", "成绩表");
        A.print('-', 30);

        System.out.print("学生\t");
        A.print(names);
        System.out.print("语文\t");
        A.print(chinese);
        System.out.print("数学\t");
        A.print(math);
        System.out.print("体育\t");
        A.print(pe);

        A.print('=', 30);
    }
}
