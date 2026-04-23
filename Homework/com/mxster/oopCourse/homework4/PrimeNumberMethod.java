package com.mxster.oopCourse.homework4;

public class PrimeNumberMethod {
    public static void main(String[] args) {
        int primeNum = countPrimeNumbers(10000);
        System.out.println("10000以内素数个数为: " + primeNum);
    }

    public static int countPrimeNumbers(int numberOfPrimes) {
        int count = 0;
        int number = 2;

        while (number <= numberOfPrimes) {
            if (isPrime(number)) {
                count++;
            }

            number++;
        }

        return count;
    }

    public static boolean isPrime(int number) {
        for (int divisor = 2; divisor <= number / 2; divisor++)
            if (number % divisor == 0)
                return false;

        return true;
    }
}
