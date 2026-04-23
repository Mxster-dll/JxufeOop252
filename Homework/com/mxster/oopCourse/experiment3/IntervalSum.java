package com.mxster.oopCourse.experiment3;

import java.util.Scanner;

public class IntervalSum {
    public static void main(String[] args) {
        try (Scanner stdin = new Scanner(System.in)) {
            System.out.print("请输入第一个整数: ");
            int num1 = stdin.nextInt();
            System.out.print("请输入第二个整数: ");
            int num2 = stdin.nextInt();

            int sum = 0;
            for (int i = num1; i <= num2; i++) {
                sum += i;
            }

            System.out.println("\n从 " + num1 + " 到 " + num2 + " 的和为 " + sum);
        }
    }
}
