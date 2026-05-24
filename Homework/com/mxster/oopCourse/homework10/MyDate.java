package com.mxster.oopCourse.homework10;

import java.util.Date;

public class MyDate {
    private int year;
    private int month;
    private int day;

    public MyDate() {
        this(new Date());
    }

    public MyDate(long elapsedTime) {
        this(new Date(elapsedTime));
    }

    public MyDate(Date date) {
        this.year = date.getYear() + 1900;
        this.month = date.getMonth();
        this.day = date.getDate();
    }

    public MyDate(int year, int month, int day) {
        this.year = year;
        this.month = month;
        this.day = day;
    }

    public int getYear() {
        return year;
    }

    public int getMonth() {
        return month;
    }

    public int getDay() {
        return day;
    }

    public String toString() {
        return year + "年" + month + "月" + day + "日";
    }

    public void setDate(long elapsedTime) {
        Date date = new Date(elapsedTime);

        this.year = date.getYear() + 1900;
        this.month = date.getMonth();
        this.day = date.getDate();
    }
}
