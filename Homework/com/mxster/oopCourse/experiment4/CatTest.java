package com.mxster.oopCourse.experiment4;

public class CatTest {
    public static void main(String[] args) {
        Cat cat1 = new Cat();
        Cat cat2 = new Cat("Mimi");

        System.out.println(cat2.name);
        cat2.name("Juanjuan");
        System.out.println(cat2.name);
    }
}
