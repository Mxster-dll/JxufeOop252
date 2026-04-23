package com.mxster.oopCourse.homework4;

public class Puzzle {
    public static void main(String[] args) {
        System.out.println("x=1, \t y=" + continuousFraction(1, 1));
        System.out.println("x=10, \t y=" + continuousFraction(1, 10));
        System.out.println("x=50, \t y=" + continuousFraction(1, 50));
        System.out.println("x=100, \t y=" + continuousFraction(1, 100));
    }

    public static double continuousFraction(int lowerBound, int highBound) {
        if (lowerBound == highBound) {
            return 1.0 / highBound;
        }

        return 1.0 / (lowerBound + continuousFraction(lowerBound + 1, highBound));
    }
}
