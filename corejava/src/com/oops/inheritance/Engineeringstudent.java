package com.oops.inheritance;

import java.util.*;

public class Engineeringstudent extends Student  {
	Scanner sc = new Scanner(System.in);
	
	public char calculateGrade() {
		char grade;
		System.out.println("Enter the marks obtained: ");
		int marks = sc.nextInt();
		if(marks>90&&marks<=100) {
			grade = 'A';
		}
		else if(marks<=90&&marks>80) {
			grade ='B';}
			else if(marks<=80&&marks>70) {
				grade = 'C';
		}	else if(marks<=70&&marks>60) {
			grade = 'D';
	}else if(marks<=60&&marks>50) {
		grade = 'E';
}
	else if(marks<=60&&marks>50) {
		grade = 'P';
}	else if(marks<=50&&marks>40) {
	grade = 'P';
}else if(marks<=40&&marks>0) {
	grade = 'F';
}
			else {
			System.out.println("Invalid entery of marks no grade to display");
			grade = 0;
		}
		return grade;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Student s = new Engineeringstudent();
		System.out.println("The grade of the studnet is : " + s.calculateGrade());

	}

}
