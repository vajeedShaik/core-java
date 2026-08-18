package com.loopstatments;
import java.util.*;

public class Automorphic {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the required number: ");
        long n = sc.nextLong();
        boolean status = square(n);
        if(status) {
        	System.out.println("The given number is automorphic");
        }
        else {
        	System.out.println("The given number is  not automorphic");
        }
	}
	
	static boolean square(long n ) {
		long nu =n*n;
		return isautomorphic(n,nu);
	}
	
	static boolean isautomorphic(long n,long nu) {
		boolean status =false;
		String s = String.valueOf(n);
		String rev = "";
		while(nu>0) {
			int r = (int) nu%10;
			rev = String.valueOf(r) + rev;
			if(rev.equals(s)) {
				status = true;
				break;
			}
			nu /= 10;
			
		}
		return status;
	}

}
