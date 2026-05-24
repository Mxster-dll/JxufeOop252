package com.mxster.oopCourse.homework10;

import java.util.Date;

public class AccountTest {
    public static void main(String[] args) {
        SavingsAccount account1 = new SavingsAccount("0001", 1000, 0.05, new Date(), 500);

        System.out.println(account1);
        System.out.println();

        withdraw("信用卡", account1, 700);
        withdraw("信用卡", account1, 700);
        withdraw("信用卡", account1, 700);
        deposit("信用卡", account1, 300);
        deposit("信用卡", account1, 300);

        CheckingAccount account2 = new CheckingAccount("0002", 1000, 0.05, new Date());

        System.out.println(account2);
        System.out.println();

        withdraw("储蓄卡", account2, 700);
        withdraw("储蓄卡", account2, 700);
        deposit("储蓄卡", account2, 300);
    }

    private static void deposit(String name, Account account, double amount) {
        System.out.println(name + "存款 " + amount + " 元");

        account.deposit(amount);

        System.out.println("存款成功");
        System.out.println(account);
        System.out.println();
    }

    private static void withdraw(String name, Account account, double amount) {
        System.out.println(name + "取款 " + amount + " 元");

        boolean withdrawSuccess = account.withdraw(amount);

        System.out.println("取款" + (withdrawSuccess ? "成功" : "失败"));
        System.out.println(account);
        System.out.println();
    }
}
