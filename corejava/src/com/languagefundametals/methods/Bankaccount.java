package com.languagefundametals.methods;

public class Bankaccount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Bankaccount obj = new Bankaccount();
		obj.Displaydetails();

	}
	
	void Displaydetails() {
		long number = 423212748918014l;
		String name = "vajeed";
		double balance = 500000;
		String type = "saving";
		System.out.println(number);
		System.out.println(name);
		System.out.println(balance);
		System.out.println(type);
	}

}
