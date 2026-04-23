package com.mxster.oopCourse.experiment8;

public class A {
    public static void print(char c, int n) {
        System.out.println(String.valueOf(c).repeat(n));
    }

    public static void print(Number[] arr) {
        for (Number e : arr) {
            System.out.print(e + "\t");
        }
        System.out.println();
    }

    public static void print(String[] arr) {
        for (String e : arr) {
            System.out.print(e + "\t");
        }
        System.out.println();
    }
}
