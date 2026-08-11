package com.loopstatments;
import java.util.*;
public class Factors {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		factor(n);

	}
	static void factor(int n) {
		for(int i = 1;i<=n/2;i++) {
			if(n%i==0) 
				System.out.print(i +  " ");
			
		}
		System.out.print(n);
	}
	

}
