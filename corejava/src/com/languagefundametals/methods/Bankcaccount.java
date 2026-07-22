package com.languagefundametals.methods;
import java.util.*;
public class Bankcaccount {
	static String bankname = "SBI";
	static String ifsc = "SBI507167";
	static long accountno = 10012010;
	String holdername;
	int balance;
	
	Bankcaccount(String holdername, int balance){
		this.holdername = holdername;
		this.balance = balance;
		accountno ++;
	}

	void bankdetails() {
		System.out.println("Bank : " + bankname);
		System.out.println("IFSC : " + ifsc);
		System.out.println("accountno : " + accountno);
		System.out.println("username : " + holdername);
		System.out.println("balance : " + balance);
		System.out.println("*******************************");
	
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

		
		Bankcaccount b = new Bankcaccount("vajeed", 100000);
		b.bankdetails();
		

		
		Bankcaccount b1 = new Bankcaccount("ali", 200000);
		b1.bankdetails();

		

	}

}
