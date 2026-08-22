package com.loopstatments;
import java.util.*;
public class Numberfoundornot {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the random number: ");
		int random = sc.nextInt();
		int n=3;
		while(n>0) {
			System.out.println("You left with the " + n +" chances");
			System.out.println("Enter the guessing number");
			int guessing = sc.nextInt();
			if(random==guessing) {
				System.out.println("The guessed number is corret");
				break;
				}
			else {
				System.out.println("The guessed number is not correct continue with the left chances");
			}
			System.out.println("*****************************************************************************");
			n-=1;
		}
	}

}
