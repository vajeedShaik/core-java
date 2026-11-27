package com.collections.list;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Removenull {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Object> numbers = new ArrayList<>();
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the total array size");
		int total = sc.nextInt();
		
		for(int i = 0; i< total;i++) {
			System.out.println("enter the element: ");
			String num = sc.next();
			
			if(num.equalsIgnoreCase("null"))
				numbers.add(null);
			else
				numbers.add(Integer.parseInt(num));
			
		}
		System.out.println("The array before removing the null values: " + numbers);
		
		for(int i = 0; i< numbers.size(); i++) {
			if(numbers.get(i)==null) {
				numbers.remove(i);
			    i--;
			
			}
		}
		
		System.out.println("The array after removing nulls values: " + numbers);

	}

}
