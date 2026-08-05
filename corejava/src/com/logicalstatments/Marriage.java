package com.logicalstatments;
import java.util.*;

public class Marriage {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("what is you name ");
		String name = sc.next();
		System.out.println("Hi mr " + name);
		System.out.println("what is ur age: ");
		int age = sc.nextInt();
		if (age>=27 & age <=29) {
			System.out.println("What is you assets: ");
			double assets = sc.nextDouble();
			System.out.println("what is your salary in LPA and assets");
			int sal = sc.nextInt();
			if (assets >= 50000000 | sal >= 45) {
				System.out.println("Do you smoke");
				boolean ans = sc.nextBoolean();
				if (!ans) {
					System.out.println("Do you have sibilings");
					boolean res = sc.nextBoolean();
					if (!res) {
						System.out.println("How much dowary u are expecting: ");
						int dowary = sc.nextInt();
						if(dowary>= 0 & dowary <2000000) {
							System.out.println("we are ready to give! ");
						}else {
							System.out.println("we cant afford that much thankyou !");
						}
					}else {
						System.out.println("OMG we will get back to you !");
					}
				}else {
					System.out.println("Change you habit! Thankyou");
				}
				
			}else {
				System.out.println("u can leave for the day ");
			}
		}
		else {
			System.err.println("you can leave for the day");
		}
		

	}

}
