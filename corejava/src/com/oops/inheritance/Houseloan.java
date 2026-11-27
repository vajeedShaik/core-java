package com.oops.inheritance;

public class Houseloan extends Loanimp {

	public static void main(String[] args) {
		System.out.println("************************Welcome to Bank of Vajeed**************************");
		System.out.println("we provide House based upon your details");
		Houseloan hl = new Houseloan();
		double salary = hl.getsalary();
		int age = hl.getage();
		if(salary>=600000&&age>=25) {
			System.out.println("Basic criteria is met proceed with the next details");
			if(hl.isphonevalid()&&hl.isadhar()&&hl.ispan()) {
				System.out.println("Your enterd detais are accurate The following are interest rate upon your cibil score");
				double interest = hl.getroi()-2.5;
				System.out.println("The total rate of interest is " + interest);
				System.out.println("Are you okay with it or not (Yes/No)");
				String status = sc.next();
				if(status.equalsIgnoreCase("yes")){
					System.out.println("Your Loan got sanctioned!! The money will debit within one week of time");
				}else {
					System.out.println("Thanks for you response");
				}
			}else {
				System.out.println("Something went wrong!");
			}
		}else {
			System.out.println("Your loan got reject because you not met basic criteria!! Thankyou for choosing us !! Hope you will get it nexxt time");
		}

	}
	

}