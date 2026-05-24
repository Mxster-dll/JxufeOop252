package com.mxster.oopCourse.homework10;

import java.util.ArrayList;

import java.util.Date;

public class T8 {

    public static void main(String[] args) {

        ArrayList<Object> list = new ArrayList<>();

        list.add(new Loan());

        list.add(new Date());

        list.add("Hello, World!");

        list.add(new Circle());

        for (Object o : list) {

            System.out.println(o.toString());

        }

    }

}
