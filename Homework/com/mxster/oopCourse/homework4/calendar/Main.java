package com.mxster.oopCourse.homework4.calendar;

import java.util.Scanner;
import java.util.function.Predicate;

public class Main {
    private static final Scanner STDIN = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("""
                 ██████╗ █████╗ ██╗     ███████╗███╗   ██╗██████╗  █████╗ ██████╗
                ██╔════╝██╔══██╗██║     ██╔════╝████╗  ██║██╔══██╗██╔══██╗██╔══██╗
                ██║     ███████║██║     █████╗  ██╔██╗ ██║██║  ██║███████║██████╔╝
                ██║     ██╔══██║██║     ██╔══╝  ██║╚██╗██║██║  ██║██╔══██║██╔══██╗
                ╚██████╗██║  ██║███████╗███████╗██║ ╚████║██████╔╝██║  ██║██║  ██║
                 ╚═════╝╚═╝  ╚═╝╚══════╝╚══════╝╚═╝  ╚═══╝╚═════╝ ╚═╝  ╚═╝╚═╝  ╚═╝

                """);

        while (true) {
            YearMonthBuilder builder = new YearMonthBuilder();

            System.out.println("(使用负数表示公元前对应的年份)");
            int inputYear = getConditionalInteger(builder, "年份",
                    year -> year != 0,
                    "  !年份不能为 0");

            builder.year = (inputYear < 0) ? inputYear + 1 : inputYear; // 转为天文纪年

            builder.month = getConditionalInteger(builder, "月份",
                    month -> 1 <= month && month <= 12,
                    "  !月份应该介于 [1, 12] 之间");

            YearMonth yearMonth = builder.build();
            System.out.println();
            printCalendar(yearMonth);
            System.out.println();
        }
    }

    private static int getConditionalInteger(
            YearMonthBuilder builder, String name, Predicate<Integer> predicate, String errorInfo) {
        while (true) {
            System.out.print(String.format("请输入%s: ", name));
            String line = STDIN.nextLine();
            try {
                int rtn = Integer.parseInt(line);
                if (predicate.test(rtn)) {
                    return rtn;
                }

                System.out.println(errorInfo);
            } catch (NumberFormatException e) {
                System.out.println("  !" + name + "应该是一个整数");
            }
        }
    }

    private static void printCalendar(YearMonth yearMonth) {
        System.out.printf("     %9s %s\n", yearMonth.getMonthString(), yearMonth.getYearString());
        System.out.println("-----------------------------");
        System.out.println(" Mon Tue Wed Thu Fri Sat Sun ");

        Boolean[][] weak = new Boolean[7][7];
        int[][] days = new int[7][7];
        int row = markTable(yearMonth, weak, days);
        buildTable(row, weak, days);

        for (int i = 0; i < row; i++) {
            System.out.print(" ");
            for (int j = 0; j < 7; j++) {
                System.out.print(String.format(weak[i][j] ? weakenText("%3s") : simpleText("%3s"), days[i][j]));
                System.out.print(" ");
            }
            System.out.println();
        }
    }

    private static int markTable(YearMonth yearMonth, Boolean[][] weak, int[][] days) {
        if (yearMonth.isCalenderChangeMonth()) {
            days[0][0] = 1;
            days[0][4] = 15;
            weak[0][0] = false;

            return 3;
        }

        YearMonth lastMonth = yearMonth.lastMonth();
        int weekday = Date.of(yearMonth, 1).weekday();
        int row = (weekday - 1 + yearMonth.days()) / 7 + 1;
        int lastColumn = (weekday - 1 + yearMonth.days()) % 7;

        days[0][0] = lastMonth.lastDay() - weekday;
        weak[0][0] = true;

        days[0][weekday - 1] = 1;
        weak[0][weekday - 1] = false;

        days[row - 1][lastColumn] = 1;
        weak[row - 1][lastColumn] = true;

        return (lastColumn == 0) ? row - 1 : row;
    }

    private static void buildTable(int row, Boolean[][] weak, int[][] days) {
        boolean isWeaken = false;
        int currentDay = 1;
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < 7; j++) {
                if (weak[i][j] != null) {
                    isWeaken = weak[i][j];
                }
                if (days[i][j] != 0) {
                    currentDay = days[i][j];
                }

                weak[i][j] = isWeaken;
                days[i][j] = currentDay++;
            }
        }
    }

    private static String simpleText(String text) {
        return String.format("\033[37m%s\033[0m", text);
    }

    private static String weakenText(String text) {
        return String.format("\033[30;2m%s\033[0m", text);
    }
}
