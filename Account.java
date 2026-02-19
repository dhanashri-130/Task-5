package com.elevatelabs.bank;
import java.util.ArrayList;
import java.util.Scanner;

public class Account {
    String name;
    double balance;
    ArrayList<String> history = new ArrayList<>();

    Account(String name, double balance) {
        this.name = name;
        this.balance = balance;
        history.add("Account opened with balance: " + balance);
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            history.add("Deposited: " + amount);
            System.out.println("Money deposited successfully.");
        } else {
            System.out.println("Invalid amount.");
        }
    }

    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
            history.add("Withdrawn: " + amount);
            System.out.println("Money withdrawn successfully.");
        } else {
            System.out.println("Not enough balance.");
        }
    }

    void showBalance() {
        System.out.println("Current Balance: " + balance);
    }
    void showHistory() {
        System.out.println("\nTransaction History:");
        for (String t : history) {
            System.out.println(t);
        }
    }
}


