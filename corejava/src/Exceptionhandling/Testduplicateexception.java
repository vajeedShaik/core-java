package Exceptionhandling;

import java.util.Scanner;

public class Testduplicateexception {

	public static void main(String[] args) throws Duplicateexception {
		// TODO Auto-generated method stub
		String arr[] = {"vajeed","shafiq","ranjith","ali","nikhil"};
		System.out.println("Enter the new user");
		Scanner sc = new Scanner(System.in);
		String newuser = sc.next();
		for(int i = 0; i <arr.length; i++) {
			if(!newuser.equalsIgnoreCase(arr[i])) {
				System.out.println("The user is added ");
				break;
			}else {
				throw new Duplicateexception("The user already existed");
			}
		}

	}

}
