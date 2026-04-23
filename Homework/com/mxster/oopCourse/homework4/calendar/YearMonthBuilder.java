package com.mxster.oopCourse.homework4.calendar;

public class YearMonthBuilder {
    public int year = 0;
    public int month = 0;

    public YearMonth build() {
        return new YearMonth(year, month);
    }
}
