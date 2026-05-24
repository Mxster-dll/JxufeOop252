package com.mxster.oopCourse.homework10;

import java.util.Date;

public class CheckingAccount extends Account {

    public CheckingAccount(String account, double balance, double interestRate, Date openDate) {
        super(account, balance, interestRate, openDate);
    }

    @Override
    public String toString() {
        return "CheckingAccount[" +
                "account: " + account +
                ", balance: " + balance +
                ", interestRate: " + interestRate +
                ", openDate: " + openDate +
                "]";
    }
}
