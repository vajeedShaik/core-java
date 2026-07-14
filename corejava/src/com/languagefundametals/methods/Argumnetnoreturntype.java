package com.languagefundametals.methods;

public class Argumnetnoreturntype {
	double balance  = 10000;

	void main() {
		// TODO Auto-generated method stub
		System.out.println("Main method startedd");
		checkbalance();
		deposit(5000);
		deposit(50000);
		withdraw(30000.0f);
		System.out.println("Main method ended");

	}
	
	void checkbalance() {
		System.out.println("current balance in your account is " + balance);
	}

	void deposit(double amount) {
		balance = balance + amount;
		checkbalance();
	}
	
	void withdraw(float amount) {
		if (amount <= balance) {
		balance = balance - amount; }
		else {System.out.println("Transaction failed due to low funds");}
		checkbalance();
	}
}
