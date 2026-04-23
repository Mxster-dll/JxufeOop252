package com.mxster.oopCourse.homework4.calendar;

/**
 * 用于处理儒略历和格雷历的问题
 * 
 * @version 1.0.0
 * @date 2026.03.29
 * @author 陈煜仕
 */
public enum Calender {
    GREGORIAN, JULIAN;

    public static final int CHANGE_YEAR = 1582;
    public static final int CHANGE_MONTH = 10;
    public static final int JULIAN_END_DAY = 4;
    public static final int GREGORIAN_START_DAY = 15;
}
