package com.mxster.oopCourse.homework10;

import java.util.Date;

public class SavingsAccount extends Account {
    double overdraftLimit;
    double overdraftFee = 0;

    public SavingsAccount(String account, double balance, double interestRate, Date openDate, double overdraftLimit) {
        super(account, balance, interestRate, openDate);

        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public String toString() {
        return "SavingsAccount[" +
                "account: " + account +
                ", balance: " + balance +
                ", interestRate: " + interestRate +
                ", openDate: " + openDate +
                ", overdraftLimit: " + overdraftLimit +
                ", overdraftFee: " + overdraftFee +
                "]";
    }

    @Override
    public void deposit(double amount) {
        double totalBalance = getTotalBalance();
        setTotalBalance(totalBalance + amount);
    }

    @Override
    public boolean withdraw(double amount) {
        double totalBalance = getTotalBalance();

        if (totalBalance < amount) {
            System.out.println("额度不足");
            return false;
        } else {
            setTotalBalance(totalBalance - amount);
            return true;
        }
    }

    private double getTotalBalance() {
        return balance - overdraftFee + overdraftLimit;
    }

    private void setTotalBalance(double totalBalance) {
        if (totalBalance < overdraftLimit) {
            overdraftFee = overdraftLimit - totalBalance;
            balance = 0;
        } else {
            overdraftFee = 0;
            balance = totalBalance - overdraftLimit;
        }
    }
}
