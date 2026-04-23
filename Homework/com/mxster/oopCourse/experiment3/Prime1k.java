package com.mxster.oopCourse.experiment3;

import java.util.ArrayList;

public class Prime1k {
    public static void main(String[] args) {
        final int N = 10000;

        ArrayList<Integer> primes = new ArrayList<>();
        int[] factor = new int[N + 1];
        for (int i = 2; i <= N; i++) {
            if (factor[i] == 0) {
                factor[i] = i;
                primes.add(i);
            }

            for (int prime : primes) {
                if (prime > factor[i] || prime * i > N) {
                    break;
                }
                factor[prime * i] = prime;
            }
        }

        System.out.println("10000以内素数个数为" + primes.size());
    }
}
