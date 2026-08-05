package com.logicalstatments;
import java.util.*;

public class Selection {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the jersy no: ");
		int jersyno = sc.nextInt();
		
		switch(jersyno) {
		
		case 45:
			System.out.println("Rohit sharma");
			break;
		case 18:
			System.out.println("Virat kholi");
			break;
		case 7:
			System.out.println("MSD");
			break;
		}

	}

}
