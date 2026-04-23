package com.mxster.oopCourse.experiment2;

import java.util.Scanner;

public class DigitSum {
    public static void main(String[] args) {
        try (Scanner stdin = new Scanner(System.in)) {
            System.out.print("Enter a number between 0 and 1000: ");

            int number = stdin.nextInt();

            int digitSum = 0;
            for (int i = number; i != 0; i /= 10) {
                digitSum += i % 10;
            }

            System.out.println("The sum of the digits is " + digitSum);
        }
    }
}
