package com.mxster.oopCourse.experiment4;

import java.util.GregorianCalendar;

public class UseCalendar {
    public static void main(String[] args) {
        GregorianCalendar calendar = new GregorianCalendar();
        System.out.println("当前时间: ");
        print(calendar);

        System.out.println();

        System.out.println("1234567898765ms 后的时间: ");
        calendar.setTimeInMillis(1234567898765l);
        print(calendar);
    }

    private static void print(GregorianCalendar calendar) {
        System.out.println("年: " + calendar.get(GregorianCalendar.YEAR));
        System.out.println("月: " + calendar.get(GregorianCalendar.MONTH));
        System.out.println("日: " + calendar.get(GregorianCalendar.DAY_OF_MONTH));
    }
}
