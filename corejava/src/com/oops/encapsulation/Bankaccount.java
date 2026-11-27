package com.oops.encapsulation;

public class Bankaccount {

	private String name;
	private long accno;
	private double balance;
	public Bankaccount() {
		this.balance = 5000;
	}
	public void setAccountNumber(long accno) {
	    this.accno = accno;
	}

	public void setHolderName(String name) {
	    this.name = name;
	}

	public void setdeposit(double amount) {
		if( amount >= 0){
			balance = balance + amount;
			System.out.println("The deposited amount is : " + amount);
			System.out.println("The remaining balance in account is : " + balance);
			}
	}
	
	public void getwithdraw(double amount) {
		if( amount >= 0 && amount <= balance){
			balance = balance - amount;
			System.out.println("The withdrawn  amount is : " + amount);
			System.out.println("The remaining balance in account is : " + balance);
			}
		
	}
	
	public double getbalance() {
		return balance;
	}
	
	public String getname() {
		return name;
	}
	
	public long getaccno() {
		return accno;
	}
}
