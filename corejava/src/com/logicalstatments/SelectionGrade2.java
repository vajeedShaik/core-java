package com.logicalstatments;
import java.util.*;

public class SelectionGrade2 {
//	char grade (int marks) {
//		int prc = (marks/10);
//		return switch(prc) {
//		case 10,9 -> 'A';
//		case 8 -> 'B';
//		case 7 -> 'c';
//		case 6 -> 'D';
//		case 5 -> 'E';
//		default -> 'F';
//		};
//	}
	char grade(int marks) {
		int prc = (marks/10);
		char g = switch(prc) {
		case 10 ,9 -> {
			yield 'A';

		}
		
		case 8 -> {
			yield 'B';
		}
		case 7 -> {
			yield 'c';
			}
		case 6 -> {
			yield 'D';
		}
		default ->{
			yield 'F';
	}
		};
		return g;
	}
	void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		int marks =sc.nextInt();
		System.out.println("Grade : "+ grade(marks));
	}

}
