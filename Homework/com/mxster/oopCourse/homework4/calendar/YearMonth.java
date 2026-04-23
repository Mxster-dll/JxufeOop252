package com.mxster.oopCourse.homework4.calendar;

/**
 * 包含年份的月份对象。
 * 
 * 直接使用年月日存储 {@code Date} 对象处理起来并不方便，因为其实年份和月份经常一起出现，
 * 处理月份信息时常常依赖于年份，因此需要一个 {@code YearMonth} 对象来保存年份和月份信息。
 * 
 * @version 1.0.0
 * @date 2026.03.29
 * @author 陈煜仕
 */
public class YearMonth implements Comparable<YearMonth> {
    public static final YearMonth CALENDER_CHANGE_MONTH = YearMonth.of(Calender.CHANGE_YEAR, Calender.CHANGE_MONTH);

    public final int year;
    public final int month;

    public YearMonth(int year, int month) {
        if (month < 1 || month > 12) {
            throw new IllegalArgumentException(
                    String.format("非法的月份: %d. 月份应该介于 [1, 12] 之间", month));
        }

        this.year = year;
        this.month = month;
    }

    public static YearMonth of(int year, int month) {
        return new YearMonth(year, month);
    }

    public static boolean isLeapYear(int year) {
        if (year % 100 == 0) {
            return year % 400 == 0;
        } else {
            return year % 4 == 0;
        }
    }

    private static String yearToString(int year) {
        if (year > 0) {
            return String.valueOf(year);
        } else {
            return "BC" + (1 - year);
        }
    }

    @Override
    public String toString() {
        return ((year > 0) ? year : "公元前" + (1 - year)) + "年" + month + "月";
    }

    @Override
    public int compareTo(YearMonth o) {
        if (year != o.year) {
            return year - o.year;
        }

        return month - o.month;
    }

    public int lastDay() {
        return switch (month) {
            case 2 -> isLeapYear(year) ? 29 : 28;
            case 1, 3, 5, 7, 8, 10, 12 -> 31;
            case 4, 6, 9, 11 -> 30;
            default -> throw new IllegalArgumentException("非法的月份: " + month);
        };
    }

    public YearMonth lastMonth() {
        if (month == 1) {
            return YearMonth.of(year - 1, 12);
        } else {
            return YearMonth.of(year, month - 1);
        }
    }

    public int days() {
        if (year == Calender.CHANGE_YEAR && month == Calender.CHANGE_MONTH) {
            return 21;
        }

        return lastDay();
    }

    public boolean isCalenderChangeMonth() {
        return year == Calender.CHANGE_YEAR
                && month == Calender.CHANGE_MONTH;
    }

    public String dayRangeText() {
        return isCalenderChangeMonth()
                ? String.format("[1, %d] 或 [%d, 31]", Calender.JULIAN_END_DAY, Calender.GREGORIAN_START_DAY)
                : String.format("[1, %d]", days());
    }

    public boolean hasDay(int day) {
        if (isCalenderChangeMonth()
                && (Calender.JULIAN_END_DAY < day && day < Calender.GREGORIAN_START_DAY)) {
            return false;
        }

        return 1 <= day && day <= days();
    }

    public String getMonthString() {
        return switch (month) {
            case 1 -> "January";
            case 2 -> "February";
            case 3 -> "March";
            case 4 -> "April";
            case 5 -> "May";
            case 6 -> "June";
            case 7 -> "July";
            case 8 -> "August";
            case 9 -> "September";
            case 10 -> "October";
            case 11 -> "November";
            case 12 -> "December";
            default -> throw new IllegalArgumentException("非法的月份: " + month);
        };
    }

    public String getYearString() {
        return yearToString(year);
    }
}
