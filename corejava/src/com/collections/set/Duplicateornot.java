package com.collections.set;

import java.util.HashSet;

public class Duplicateornot {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] nums = {1, 2, 3, 4, 2};
		boolean status = false;
		HashSet<Integer> set = new HashSet<>();
		for(int num : nums) {
			
			if(!set.add(num)) {
				status = true;
				break;
			}
			
		}
	
			System.out.println(status);
		
		
		}
	

}
