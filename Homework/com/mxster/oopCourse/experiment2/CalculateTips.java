package com.mxster.oopCourse.experiment2;

import java.util.Scanner;

public class CalculateTips {
    public static void main(String[] args) {
        try (Scanner stdin = new Scanner(System.in)) {
            System.out.print("Enter the subtotal and a gratuity rate: ");

            double subtotal = stdin.nextDouble();
            double gratuityRate = stdin.nextDouble();

            double gratuity = subtotal * gratuityRate / 100;
            double total = subtotal + gratuity;

            System.out.printf("The gratuity is $%.2f and total is $%.2f", gratuity, total);
        }
    }
}
