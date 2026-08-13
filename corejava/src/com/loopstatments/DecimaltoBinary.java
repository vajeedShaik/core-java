package com.loopstatments;
import java.util.*;

public class DecimaltoBinary {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number to convert: ");
        int n = sc.nextInt();
        display(n);
	}
	
	static void display(int n) {
		String binval = "";
		while (n>0) {
			if(n%2==1) {
				binval = "1" + binval;
			}else {
				binval = "0" + binval;
			}
			n /= 2;
		}
		System.out.println("The converted vlaue for the given number is : " + binval);
	}

}
