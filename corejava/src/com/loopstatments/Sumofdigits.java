package com.loopstatments;
import java.util.*;
public class Sumofdigits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
    int total = digitsum(n);
    System.out.println("The total sum of the digits is : " + total);
	}
	
	static int digitsum(int n) {
		int total = 0;
		int  r = 0;
		while(n>0) {
			r = n%10;
			total += r;
			n = n/10;
		}
		
		return total;
	}
	
	

}
