package com.collections.set;


import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

public class commonelement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> list1 = Arrays.asList(10, 20, 30, 40);
		List<Integer> list2 = Arrays.asList(30, 40, 50, 60);
		
		HashSet<Integer> list11 = new HashSet<>(list1);
		HashSet<Integer> list12 = new HashSet<>(list2);
		list11.retainAll(list12);
		System.out.println(list11);
	}

}
