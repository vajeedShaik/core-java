package com.languagefundametals.constructors;

public class Bankconstructor {
	String holdername;
	long accountno;
	double balance;
	Bankconstructor(){
		this("unknown");
	}
	Bankconstructor(String holdername){
		this(holdername,0);
	}
	
	Bankconstructor(String holdername, long accountno){
		this(holdername,accountno,0);
	}
	
	Bankconstructor(String holdername, long accountno, double balance){
		this.holdername = holdername;
		this.accountno = accountno;
		this.balance = balance;
	}
	void display() {
		System.out.println("The holder name is : " + holdername);
		System.out.println("The holder account number " + accountno);
		System.out.println("The balance is : " + balance);
		System.out.println("************************************************");
	}
	public static void main(String[] args) {
		Bankconstructor b = new Bankconstructor();
		b.display();
		Bankconstructor b1 = new Bankconstructor("vajeed");
		b1.display();
		Bankconstructor b2 = new Bankconstructor("vajeed",4582919108l);
		b2.display();
		Bankconstructor b3 = new Bankconstructor("vajeed",4582919108l,3000000);
		b3.display();
		
		
		
	}

}
