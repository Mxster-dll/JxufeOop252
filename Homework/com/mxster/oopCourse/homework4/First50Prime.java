package com.mxster.oopCourse.homework4;

import java.util.ArrayList;

public class First50Prime {
    public static void main(String[] args) {
        System.out.println("The first 50 prime numbers are ");
        System.out.println();

        final int N = 1000;

        ArrayList<Integer> primes = new ArrayList<>();
        int[] factor = new int[N + 1];
        for (int i = 2; i <= N; i++) {
            if (factor[i] == 0) {
                factor[i] = i;
                primes.add(i);

                System.out.print(i + " ");
                if (primes.size() % 10 == 0) {
                    System.out.println();
                }
                if (primes.size() == 50) {
                    break;
                }
            }

            for (int prime : primes) {
                if (prime > factor[i] || prime * i > N) {
                    break;
                }
                factor[prime * i] = prime;
            }
        }
    }
}
