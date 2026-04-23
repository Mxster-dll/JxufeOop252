package com.mxster.oopCourse.experiment4;

public class RectangleTest {
    public static void main(String[] args) {
        Rectangle r1 = new Rectangle(4, 40);
        System.out.println("::r1::");
        System.out.println("宽: " + r1.getWidth());
        System.out.println("高:" + r1.getHeight());
        System.out.println("面积: " + r1.getArea());
        System.out.println("周长: " + r1.getPerimeter());

        System.out.println();

        Rectangle r2 = new Rectangle(3.9, 35.9);
        System.out.println("::r2::");
        System.out.println("宽: " + r2.getWidth());
        System.out.println("高:" + r2.getHeight());
        System.out.println("面积: " + r2.getArea());
        System.out.println("周长: " + r2.getPerimeter());
    }
}
