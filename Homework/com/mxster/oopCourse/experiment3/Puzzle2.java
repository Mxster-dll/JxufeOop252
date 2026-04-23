package com.mxster.oopCourse.experiment3;

public class Puzzle2 {
    public static void main(String[] args) {
        System.out.println("结果是: " + continuousFraction(1, 100));
    }

    public static double continuousFraction(int lowerBound, int highBound) {
        if (lowerBound == highBound) {
            return 1.0 / highBound;
        }

        return 1.0 / (lowerBound + continuousFraction(lowerBound + 1, highBound));
    }
}
