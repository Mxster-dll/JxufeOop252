package com.mxster.oopCourse.experiment7;

import java.util.ArrayList;
import java.util.Date;

public class Account {
    private int id = 0;
    private String name;

    private double balance = 0.0;
    private ArrayList<Transaction> transactions = new ArrayList<>();
    private static double annualInterestRate = 0.0;
    private Date dateCreated;

    Account() {
        dateCreated = new Date();
    }

    Account(int id, double balance) {
        this();
        this.id = id;
        this.balance = balance;
    }

    Account(int id, String name, double balance) {
        this(id, balance);
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public double getAnnualInterestRate() {
        return annualInterestRate;
    }

    public void setAnnualInterestRate(double annualInterestRate) {
        Account.annualInterestRate = annualInterestRate;
    }

    public Date getDateCreated() {
        return dateCreated;
    }

    public double getMonthlyInterest() {
        return balance * annualInterestRate / 12 / 100;
    }

    public Transaction[] getTransactions() {
        return transactions.toArray(new Transaction[transactions.size()]);
    }

    public boolean withdraw(double amount) {
        transactions.add(new Transaction('W', amount, balance, "取款"));
        if (balance < amount) {
            System.out.println("余额不足");
            return false;
        } else {
            balance -= amount;
            return true;
        }
    }

    public void deposit(double amount) {
        transactions.add(new Transaction('D', amount, balance, "存款"));
        balance += amount;
    }
}
