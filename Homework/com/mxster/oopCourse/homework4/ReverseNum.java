package com.mxster.oopCourse.homework4;

import java.util.Scanner;

public class ReverseNum {
    public static void main(String[] args) {
        try (Scanner stdin = new Scanner(System.in)) {
            System.out.print("请输入一个数字: ");
            int num = stdin.nextInt();

            System.out.println("反转后的数字为: " + reverse(num));

        }
    }

    public static int reverse(int number) {
        int reverse = 0;
        for (int remain = number; remain != 0; remain /= 10) {
            reverse *= 10;
            reverse += remain % 10;
        }

        return reverse;
    }
}
