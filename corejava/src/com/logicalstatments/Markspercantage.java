package com.logicalstatments;
import java.util.*;

public class Markspercantage {
	
	String markspinfo(double marks) {
		String grade = "";
		if (marks> 100 || marks < 0) {
			System.out.println("Invalid marks");
		}
		else if (marks >= 90) {
			grade = "excellent";
		}
		
		else if (marks >=80) {
			grade = "good";
		} else if (marks >= 70) {
			grade = "average";
		} else if (marks >=60) {
			grade = "better";
		} else if (marks >= 50) {
			grade = "ok";
		}else if (marks >= 35) {
			grade = "passed";
		}else {
			grade = "failed";
		}
		return grade;
	}
      void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		double marksp = sc.nextDouble();
		System.out.println("The grade of the student is : " + markspinfo(marksp)
);

	}

}
