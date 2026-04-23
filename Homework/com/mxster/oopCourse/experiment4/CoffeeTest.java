package com.mxster.oopCourse.experiment4;

public class CoffeeTest {
    public static void main(String[] args) {
        System.out.println("::购买咖啡...");
        Coffee[] coffees = Coffee.buy(6);

        System.out.println();

        System.out.println("::开始品尝...");
        for (Coffee coffee : coffees) {
            coffee.drink();
        }
    }
}
