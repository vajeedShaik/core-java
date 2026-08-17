package com.arrays;
import java.util.*;

public class Firstarray {
	
	void main() {
		int[] numbers = new int[10];
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the numbers");
		for(int i = 0;i<numbers.length;i++) {
			numbers[i] = sc.nextInt();
		}
		
		System.out.println(Arrays.toString(numbers));
	}

}
