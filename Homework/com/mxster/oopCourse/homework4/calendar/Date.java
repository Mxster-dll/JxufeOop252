package com.mxster.oopCourse.homework4.calendar;

public class Date implements Comparable<Date> {
    public static final Date JULIAN_END_DATE = Date.of(
            YearMonth.CALENDER_CHANGE_MONTH, Calender.JULIAN_END_DAY);
    public static final Date GREGORIAN_START_DATE = Date.of(
            YearMonth.CALENDER_CHANGE_MONTH, Calender.GREGORIAN_START_DAY);

    public final YearMonth yearMonth;
    public final int day;

    public Date(YearMonth yearMonth, int day) {
        if (!yearMonth.hasDay(day)) {
            throw new IllegalArgumentException(String.format(
                    "非法的日期: %d. %s 的日期应该介于 %s 之间", day, yearMonth, yearMonth.dayRangeText()));
        }

        this.yearMonth = yearMonth;
        this.day = day;
    }

    public static Date of(YearMonth yearMonth, int year) {
        return new Date(yearMonth, year);
    }

    @Override
    public int compareTo(Date o) {
        if (yearMonth.compareTo(o.yearMonth) != 0) {
            return yearMonth.compareTo(o.yearMonth);
        }

        return day - o.day;
    }

    private Calender calender() {
        return compareTo(JULIAN_END_DATE) <= 0 ? Calender.JULIAN : Calender.GREGORIAN;
    }

    public int weekday() {
        int year = yearMonth.year, month = yearMonth.month, day = this.day;
        if (month == 1 || month == 2) {
            year--;
            month += 12;
        }

        int c = year / 100;
        int y = year - c * 100;
        int m = month;
        int d = day;

        int w = switch (calender()) {
            case GREGORIAN -> zellerForGregorian(c, y, m, d);
            case JULIAN -> zellerForJulian(c, y, m, d);
        };
        w = (w % 7 + 7) % 7;

        return (w == 0) ? 7 : w;
    }

    private static int zellerForGregorian(int c, int y, int m, int d) {
        return y + y / 4 + c / 4 - 2 * c + 13 * (m + 1) / 5 + d - 1;
    }

    private static int zellerForJulian(int c, int y, int m, int d) {
        return y + y / 4 + c / 4 - 2 * c + 13 * (m + 1) / 5 + d + 2;
    }
}
