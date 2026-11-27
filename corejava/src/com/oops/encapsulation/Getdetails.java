package com.oops.encapsulation;

import java.util.*;

public class Getdetails {

    public static void main(String[] args) {

        Bankaccount acc = new Bankaccount();

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the bank account holder name: ");
        String name = sc.next();
        acc.setHolderName(name);

        System.out.println("Enter the bank account number: ");
        long accno = sc.nextLong();
        acc.setAccountNumber(accno);

        System.out.println("Enter the deposit amount: ");
        double amount = sc.nextDouble();
        acc.setdeposit(amount);

        System.out.println("Enter the withdrawal amount: ");
        amount = sc.nextDouble();
        acc.getwithdraw(amount);

        System.out.println("\n--- Account Details ---");
        System.out.println("Account Holder Name: " + acc.getname());
        System.out.println("Account Number: " + acc.getaccno());
        System.out.println("Final Balance: " + acc.getbalance());

        sc.close();
    }
}