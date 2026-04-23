package com.mxster.oopCourse.experiment5;

import java.util.Random;

public class StopWatchTest {
    public static void main(String[] args) {
        StopWatch stopWatch = new StopWatch();

        Random random = new Random();

        int[] a = new int[100000];
        for (int i = 0; i < 100000; i++) {
            a[i] = random.nextInt(100000000);
        }

        stopWatch.start();

        for (int i = 0; i < a.length; i++) {
            for (int j = i + 1; j < a.length; j++) {
                if (a[i] > a[j]) {
                    int tmp = a[i];
                    a[i] = a[j];
                    a[j] = tmp;
                }
            }
        }

        stopWatch.stop();

        System.out.println("耗时：" + stopWatch.getElapsedTime() + "ms");
    }
}
