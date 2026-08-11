package com.loopstatments;
import java.util.Scanner;
public class Perfectnumber {

  void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number : ");
		int n = sc.nextInt();
		boolean status = isperfectnumber(n);
		if(status){
		System.out.println(n + " is perfect ");
		}
		else {
			System.out.println(n + " is not perfect ");
		}

	}
	boolean isperfectnumber(int n) {
		boolean status = false;
		int sum = 0;
		for(int i = 1; i<=n/2; i++) {
			if(n%i==0)
				sum += i;
		}
		if(sum==n) {
			status = true;
		}
		return status;
	}

}
