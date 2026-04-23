package com.mxster.oopCourse.experiment8;

public class StackOfIntegers {
    private int[] elements;
    private int size = 0;

    StackOfIntegers() {
        this(16);
    }

    StackOfIntegers(int capacity) {
        elements = new int[capacity];
    }

    public boolean empty() {
        return size == 0;
    }

    public int peek() {
        return elements[size - 1];
    }

    public int push(int value) {
        elements[size] = value;
        size++;

        return value;
    }

    public int pop() {
        size--;
        return elements[size];
    }

    public int getSize() {
        return size;
    }
}
