package com.loopstatments;

import java.util.Scanner;

public class Happynumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);
		    int n = sc.nextInt();
		    boolean status = magicno(n);
		    if(status) {
		    	System.out.println("The given number is happy number");
		    }
		    else {
		    	System.out.println("The given number is not happy number");
		    }
			}
			
			static boolean magicno(int n) {
				boolean status = false;
				int temp = n;
				while(temp>9) {
					int r = 0;
					int sum = 0;
					while(temp >0) {
						r =  temp%10;
						sum += Math.powExact(r, 2);
						temp /= 10;
					}
					temp = sum;
				}
				
				if(temp == 1)
					status = true;

				return status;
	}

}
