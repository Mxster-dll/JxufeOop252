package com.mxster.oopCourse.experiment2;

import java.util.Scanner;

public class TemperatureScaleConversion {
    public static void main(String[] args) {
        try (Scanner stdin = new Scanner(System.in)) {
            System.out.print("Enter a degree in Celsius: ");

            double celsius = stdin.nextDouble();
            double fahrenheit = 9.0 / 5 * celsius + 32;

            System.out.printf("%f Celsius is %f Fahrenheit", celsius, fahrenheit);
        }
    }
}
