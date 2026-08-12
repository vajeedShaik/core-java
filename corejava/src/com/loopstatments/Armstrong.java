package com.loopstatments;
import java.util.*;
public class Armstrong {
	
	static boolean isarmstrong(int n){
		boolean status = false;
		
		String digit = Integer.toString(n);
		int len = digit.length();
		int temp = n;
		int total = 0;
		int r = 0;
		while(temp > 0) {
			r = temp%10;
			total += Math.powExact(r, len);
			temp /= 10;		
		}
		if(total ==n)
			status = true;
		return status;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		boolean status = isarmstrong(n);
		if(status) {
			System.out.println("The give number " + n + " is armstrong");
		
		}
		else {
			System.out.println("The give number " + n + " is not armstrong");
			
		}
		

	}
	

}
