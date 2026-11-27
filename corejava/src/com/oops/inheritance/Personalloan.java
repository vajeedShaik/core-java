package com.oops.inheritance;

public class Personalloan extends Loanimp {

	public static void main(String[] args) {
		System.out.println("************************Welcome to Bank of Vajeed**************************");
		System.out.println("we provide personal based upon your details");
		Personalloan pl = new Personalloan();
		double salary = pl.getsalary();
		int age = pl.getage();
		if(salary>=900000&&age>=27) {
			System.out.println("Basic criteria is met proceed with the next details");
			if(pl.isphonevalid()&&pl.isadhar()&&pl.ispan()) {
				System.out.println("Your enterd detais are accurate The following are interest rate upon your cibil score");
				double interest = pl.getroi();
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
