package com.elevatelabs.bank;

import java.util.Scanner;

public class BankApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter starting balance: ");
        double balance = sc.nextDouble();

        Account acc = new Account(name, balance);

        int choice;

        do {
            System.out.println("\n---- MENU ----");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Transaction History");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter amount to deposit: ");
                double amt = sc.nextDouble();
                acc.deposit(amt);

            } else if (choice == 2) {
                System.out.print("Enter amount to withdraw: ");
                double amt = sc.nextDouble();
                acc.withdraw(amt);

            } else if (choice == 3) {
                acc.showBalance();

            } else if (choice == 4) {
                acc.showHistory();

            } else if (choice == 5) {
                System.out.println("Thank you for banking with us!");

            } else {
                System.out.println("Invalid choice.");
            }

        } while (choice != 5);

        sc.close();
    }
}
