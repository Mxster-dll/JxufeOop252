package com.mxster.oopCourse.experiment3;

import java.util.Scanner;

enum Rsp {
    ROCK,
    SCISSORS,
    PAPER;

    @Override
    public String toString() {
        return switch (this) {
            case ROCK -> "石头";
            case SCISSORS -> "剪刀";
            case PAPER -> "布";
        };
    }

    public Rsp superior() {
        return values()[(ordinal() + 1) % 3];
    }

    public Rsp inferior() {
        return values()[(ordinal() - 1 + 3) % 3];
    }
}

public class RSPGame {
    public static void main(String[] args) {
        final double DIFFICULTY = 0.6; // 电脑获胜概率

        try (Scanner stdin = new Scanner(System.in)) {
            System.out.println("::欢迎来到石头剪刀布游戏！::");
            System.out.println();
            System.out.println("  1 石头");
            System.out.println("  2 剪刀");
            System.out.println("  3 布");
            System.out.println();
            System.out.print("请输入你的选择: ");
            int userChoiceCode = stdin.nextInt();
            System.out.println();

            Rsp userChoice = Rsp.values()[userChoiceCode - 1];
            System.out.println("你选择了: " + userChoice);

            if (Math.random() < DIFFICULTY) {
                Rsp computerChoice = userChoice.superior();
                System.out.println("电脑选择了: " + computerChoice);
                System.out.println();
                System.out.println("很遗憾，你输了！");
            } else if (Math.random() < 0.5) {
                Rsp computerChoice = userChoice;
                System.out.println("电脑选择了: " + computerChoice);
                System.out.println();
                System.out.println("平局！");
            } else {
                Rsp computerChoice = userChoice.inferior();
                System.out.println("电脑选择了: " + computerChoice);
                System.out.println();
                System.out.println("恭喜你，你赢了！");
            }
        }
    }
}