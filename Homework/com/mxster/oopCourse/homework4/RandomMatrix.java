package com.mxster.oopCourse.homework4;

import java.util.Scanner;
import java.util.Random;

public class RandomMatrix {
    public static void main(String[] args) {
        try (Scanner stdin = new Scanner(System.in)) {
            System.out.print("请输入n: ");
            int n = stdin.nextInt();

            Random random = new Random();
            for (int i = 0; i < n; i++) {
                System.out.println();
                for (int j = 0; j < n; j++) {
                    System.out.print(random.nextBoolean() ? "1 " : "0 ");
                }
            }
        }
    }
}
