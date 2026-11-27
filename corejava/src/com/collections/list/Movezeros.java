package com.collections.list;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Movezeros {
	
public static void main(String args[]) {
	List<Integer> numbers = new ArrayList<>(
		Arrays.asList(0,1,0,3,2)
	);

	int k = 0;
	for(int i = 0;i < numbers.size();i++) {
		if(numbers.get(i) != 0) {
			int temp = numbers.get(i);
			numbers.set(i, numbers.get(k));
			numbers.set(k, temp);
			k ++;
		}
	}
	
	System.out.println(numbers);
}
}
