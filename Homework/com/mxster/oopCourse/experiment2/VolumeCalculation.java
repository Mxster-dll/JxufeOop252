package com.mxster.oopCourse.experiment2;

import java.util.Scanner;

public class VolumeCalculation {
    public static void main(String[] args) {
        try (Scanner stdin = new Scanner(System.in)) {
            System.out.print("Enter the radius and length of a cylinder: ");
            double radius = stdin.nextDouble();
            double length = stdin.nextDouble();

            double area = radius * radius * Math.PI;
            double volume = area * length;

            System.out.println("The area is " + area);
            System.out.println("The volume is " + volume);
        }
    }
}
