package com.mxster.oopCourse.experiment4;

import java.util.Random;

public class Coffee {
    private static Random random = new Random();

    private int price;
    private int soberEnhance;

    private Coffee() {
        this.price = 2;
        this.soberEnhance = random.nextInt(6) + 1;
    }

    public int getPrice() {
        return price;
    }

    public int getSoberEnhance() {
        return soberEnhance;
    }

    /**
     * 根据精神提升值返回对应的颜色
     * 1: 普通 白色
     * 2: 优秀 绿色
     * 3: 精良 蓝色
     * 4: 史诗 紫色
     * 5: 传说 金色
     * 6: 极品 红色
     */
    private String getNumberColor() {
        return switch (soberEnhance) {
            case 1 -> "\033[38;5;15m";
            case 2 -> "\033[38;5;10m";
            case 3 -> "\033[38;5;12m";
            case 4 -> "\033[38;5;13m";
            case 5 -> "\033[38;5;178m";
            case 6 -> "\033[38;5;9m";
            default -> "\033[0m";
        };
    }

    @Override
    public String toString() {
        String colorCode = getNumberColor();
        return "\033[38;5;137m咖啡\033[0m" +
                "\033[38;5;237m[饮用后" +
                "\033[38;5;116m精神" +
                colorCode + "+" + soberEnhance +
                "\033[38;5;237m]\033[0m";
    }

    public void drink() {
        String colorCode = getNumberColor();
        System.out.printf("你喝了一杯 %s, \033[38;5;116m精神" + colorCode + "+%d\033[0m!\n",
                toString(), soberEnhance);
    }

    public static Coffee buy() {
        Coffee coffee = new Coffee();
        System.out.printf("你买了一杯 %s, 花费 \033[38;5;178m$%d\033[0m\n",
                coffee.toString(), coffee.price);
        return coffee;
    }

    public static Coffee[] buy(int n) {
        Coffee[] coffees = new Coffee[n];
        for (int i = 0; i < n; i++) {
            coffees[i] = buy();
        }
        return coffees;
    }
}