package com.languagefundametals.methods;
import java.util.Scanner;

public class Returntypeargument {
	
	double getsalary(){
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the required salary");
		double salary = sc.nextDouble();
		return salary;
	}
	
	double getbonus() {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the bonus amount");
		double bonus = sc.nextDouble();
		return bonus;
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Returntypeargument rc = new Returntypeargument();
		System.out.println("the salary is : " + 	(rc.getsalary() + rc.getbonus()));
		
		

	}

}
