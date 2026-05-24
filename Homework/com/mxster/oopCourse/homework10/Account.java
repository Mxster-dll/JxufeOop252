package com.mxster.oopCourse.homework10;

import java.util.Date;

public class Account {
    protected String account;
    protected double balance;
    protected double interestRate;
    protected Date openDate;

    public Account(String account, double balance, double interestRate, Date openDate) {
        this.account = account;
        this.balance = balance;
        this.interestRate = interestRate;
        this.openDate = openDate;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public boolean withdraw(double amount) {
        if (balance < amount) {
            System.out.println("余额不足");
            return false;
        } else {
            balance -= amount;
            return true;
        }
    }
}
