package com.mxster.oopCourse.experiment3;

import java.util.Scanner;

public class SortThreeNumbers {
    public static void main(String[] args) {
        System.out.print("请输入三个整数: ");

        int[] nums = new int[3];
        try (Scanner stdin = new Scanner(System.in)) {
            for (int i = 0; i < 3; i++) {
                nums[i] = stdin.nextInt();
            }
        }

        swapIfGreater(nums, 0, 1);
        swapIfGreater(nums, 1, 2);
        swapIfGreater(nums, 0, 1);

        System.out.printf("%d < %d < %d\n", nums[0], nums[1], nums[2]);
    }

    private static void swapIfGreater(int[] nums, int i, int j) {
        if (nums[i] < nums[j]) {
            return;
        }

        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}
