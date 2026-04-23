package com.mxster.oopCourse.experiment3;

public class Puzzle {
    public static void main(String[] args) {
        double res = 0;
        for (int i = 100; i >= 1; i--) {
            res += i;
            res = 1 / res;
        }

        System.out.println("结果是: " + res);
    }
}
