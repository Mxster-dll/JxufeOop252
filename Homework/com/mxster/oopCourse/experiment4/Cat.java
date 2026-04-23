package com.mxster.oopCourse.experiment4;

public class Cat {
    public String name;

    public Cat() {
        System.out.println("新来了一只猫咪！它还没有名字");
    }

    public Cat(String name) {
        this.name = name;
        System.out.println("新来了一只猫咪！他叫 " + name);
    }

    public String getName() {
        return name;
    }

    public void name(String name) {
        this.name = name;
    }
}
