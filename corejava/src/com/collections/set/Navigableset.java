package com.collections.set;

import java.util.NavigableSet;
import java.util.TreeSet;

public class Navigableset {
	
	public static void main(String[] args) {
		NavigableSet<Integer> set = new TreeSet<>();
		set.add(10);
		set.add(30);
		set.add(40);
		set.add(20);
		set.add(15);
		set.add(5);
		System.out.println(set);
		
		System.out.println(set.lower(10));
		System.out.println(set.floor(8));
		System.out.println(set.ceiling(40));
		System.out.println(set.higher(12));
		
		TreeSet<Integer> tset = new TreeSet<>();
		
		
		tset.add(10);
		tset.add(30);
		tset.add(40);
		tset.add(20);
		tset.add(15);
		tset.add(5);
		
		System.out.println(tset);
		System.out.println(tset.size());
		System.out.println(tset.first());
		System.out.println(tset.last());
		System.out.println(tset.lower(5));
		System.out.println(tset.floor(10));
		System.out.println(tset.higher(5));
		System.out.println(tset.ceiling(10));
		System.out.println(tset.subSet(10, 80));
		
		
		
	}

}
