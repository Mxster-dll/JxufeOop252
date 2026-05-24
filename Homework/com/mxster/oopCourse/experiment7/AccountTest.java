package com.mxster.oopCourse.experiment7;

public class AccountTest {
    public static void main(String[] args) {
        Account account = new Account(
                1122,
                "George",
                1000);

        account.setAnnualInterestRate(1.5);
        account.withdraw(30);
        account.withdraw(40);
        account.withdraw(50);

        account.deposit(5);
        account.deposit(4);
        account.deposit(2);

        System.out.println("持有人姓名：" + account.getName());
        System.out.println("利率：" + account.getAnnualInterestRate());
        System.out.println("收支额：" + account.getBalance());
        System.out.println("所有的交易：");

        var allTransactions = account.getTransactions();
        for (Transaction transaction : allTransactions) {
            System.out.println(transaction.toString());
        }

    }
}
