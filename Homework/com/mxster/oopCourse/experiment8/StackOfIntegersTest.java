package com.mxster.oopCourse.experiment8;

public class StackOfIntegersTest {
    public static void main(String[] args) {
        StackOfIntegers stack = new StackOfIntegers(5);

        for (int i = 0; i < 5; i++) {
            stack.push(i);
        }

        while (!stack.empty()) {
            int peekResult = stack.peek();
            int popResult = stack.pop();

            System.out.printf("s.peek()=%d, s.pop()=%d\n", peekResult, popResult);
        }
    }
}
