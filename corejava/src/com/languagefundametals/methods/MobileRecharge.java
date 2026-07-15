package com.languagefundametals.methods;

public class MobileRecharge {

		void main() {
		// TODO Auto-generated method stub
			displayplandetails();
			rechargeamount(300.0);

	}
		void displayplandetails() {
			String planname = "unlimited299";
			int validitiy = 28;
			float data = 1.5f;
			String calls = "unlimited";
			System.out.println(planname);
			System.out.println(validitiy);
			System.out.println(data);
			System.out.println(calls);
		}
		
		void rechargeamount(double amount) {
			if (amount == 299) {
				System.out.println(amount +" " + "recharge succesful");		
			} else {
				System.out.println(amount + "invalid amount for the above pan");
			}
		}

}
