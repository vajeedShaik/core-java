
package com.languagefundametals.methods;

import java.util.Scanner;

public class Salary {

    void calculateSalary(String name, double baseSalary) {

        double hra = baseSalary * 20 / 100;
        double da = baseSalary * 10 / 100;
        double gross = baseSalary + hra + da;

        printSalary(name, baseSalary, hra, da, gross);
    }

    void printSalary(String name, double baseSalary,
                     double hra, double da, double gross) {

        System.out.println("\n------ Employee Salary Details ------");
        System.out.println("Employee Name : " + name);
        System.out.println("Base Salary   : " + baseSalary);
        System.out.println("HRA           : " + hra);
        System.out.println("DA            : " + da);
        System.out.println("Gross Salary  : " + gross);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Salary s = new Salary();

        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Base Salary: ");
        double baseSalary = sc.nextDouble();

        s.calculateSalary(name, baseSalary);

        sc.close();
    }
}