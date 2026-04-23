package com.mxster.oopCourse.experiment4;

import java.util.Date;

public class UseDate {
    public static void main(String[] args) {
        Date date = new Date();

        for (long time = (long) 1e4; time < 1e11; time *= 10) {
            date.setTime(time);
            System.out.println(date.toString());
        }
    }
}
