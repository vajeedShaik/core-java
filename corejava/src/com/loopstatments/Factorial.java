package com.loopstatments;
import java.util.*;

public class Factorial {

	void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc =  new Scanner(System.in);
		int n = sc.nextInt();
		long val = fact(n);
		System.out.println("The final factorial is : " + val);

	}
	long fact(int n) {
//		long mul = 1;
//		for(int i=n;i>=1;i--) {
//			mul *=i;
//		}
//		return mul;
		if ( n == 0 | n== 1){
			return 1;
		}
		return n*fact(n-1);
	}

}
