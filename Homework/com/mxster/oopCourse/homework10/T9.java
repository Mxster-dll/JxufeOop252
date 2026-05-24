package com.mxster.oopCourse.homework10;

public class T9 {
    public static void main(String[] args) {
        Cat cat = new Cat("Tom2", 1);
        System.out.println(cat);
        add(cat);
        System.out.println(cat);
        add(cat.id);
        System.out.println(cat);
    }

    public static void add(int age) {
        age++;
    }

    public static void add(Cat cat) {
        cat = new Cat("miaomiao", 9999);
        cat.addId();
    }
}

class Cat {

    public int id;
    private String name;

    Cat() {
        this.id = 0;
        this.name = "Tom";
    }

    Cat(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public void addId() {
        ++this.id;
    }

    public String toString() {
        return "id:" + id + ", name:" + name;
    }
}