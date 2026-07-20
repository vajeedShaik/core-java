package com.languagefundametals.methods;
import java.util.*;

public class Calculator {
	
	int add(int a , int b) {
		return a + b;
		
	}
	
	int sub(int a , int b) {
		return a- b;
	}
	
	int mul(int a, int b) {
		return a*b;
	}
	int div(int a, int b) {
		return a/b;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		Calculator obj = new Calculator();
		System.out.println("the first value a: ");
		int a = sc.nextInt();
		System.out.println("the second value b: ");
		int b = sc.nextInt();
		System.out.println("Addition of a and b is " + obj.add(a, b));
		System.out.println("subraction of a and b is " + obj.sub(a, b));
		System.out.println("multipication of a and b is " + obj.mul(a, b));
		System.out.println("division of a and b is " + obj.div(a, b));

	}

}
