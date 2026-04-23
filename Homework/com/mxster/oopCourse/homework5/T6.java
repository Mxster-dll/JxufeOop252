package com.mxster.oopCourse.homework5;

public class T6 {
    public static void main(String[] args) {
        Tmp6 t1 = new Tmp6();
        Tmp6 t2 = new Tmp6();
        System.out.println("t1's i = " +
                t1.i + " and j = " + t1.j);
        System.out.println("t2's i = " +
                t2.i + " and j = " + t2.j);
    }
}

class Tmp6 {
    static int i = 0;
    int j = 0;

    Tmp6() {
        i++;
        j = 1;
    }
}