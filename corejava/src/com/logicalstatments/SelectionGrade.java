package com.logicalstatments;
import java.util.*;
public class SelectionGrade {
	char gradeinfo(double percantage) {
		int marks = (int) (percantage/10);
		char grade ;
		switch(marks) {
		case 9 : 
			grade = 'A';
			break;
		case 8:
			grade = 'B';
			break;
		case 7:
			grade = 'C';
			break;
		case 6:
			grade = 'D';
			break;
		default :
			grade = 'F';
			break;
		}
		return grade;
		
	}
	void main(String  args[]) {
		System.out.println("enter the percantage: ");
		Scanner sc = new Scanner(System.in);
		double perc = sc.nextDouble();
		char grade = gradeinfo(perc);
		System.out.println("Grade : " + grade);
	}

}
