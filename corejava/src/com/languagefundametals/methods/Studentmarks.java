package com.languagefundametals.methods;
import java.util.Scanner;
public class Studentmarks {
	void studentdetails(String fname, String lname) {
		System.out.println("The student : " + fname + lname);
	}
	
	void totalmarks(int m1, int m2,int m3) {
		int sum = m1+m2+m3;
		System.out.println("the total marks: "+  + sum);
	}
	 void avgmarks(int m1,int m2,int m3) {
		 int sum = m1+m2+m3;
		 double avg = sum/3;
		 System.out.println("the avg of student is: " + avg);
		 
	 }

	void main(String[] args) {
		Scanner sc = new Scanner(System.in);
	
		System.out.println("enter the first name: ");
		String fs = sc.nextLine();
		System.out.println("enter the second name: ");
		String ls = sc.nextLine();
		System.out.println("enter the subject1 marks: ");
		int m1 = sc.nextInt();
		System.out.println("enter the subject2 marks: ");
		int m2 = sc.nextInt();
		System.out.println("enter the subject3 marks: ");
		int m3 = sc.nextInt();
		studentdetails(fs,ls);
		totalmarks(m1,m2,m3);
		avgmarks(m1,m2,m3);
		

	}

}
