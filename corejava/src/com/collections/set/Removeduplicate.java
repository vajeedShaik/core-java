package com.collections.set;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.SortedSet;
import java.util.TreeSet;

public class Removeduplicate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      ArrayList<Integer> list = new ArrayList<> (
    		  Arrays.asList(10,20,10,30,20,40)) ;  	
//	System.out.println(list);
//	HashSet<Integer> set= new HashSet<>(list);
//	System.out.println(set);
//      LinkedHashSet<Integer> set = new LinkedHashSet<>();
//      for(int n: list) {
//    	  if(set.add(n))
//    		  set.add(n);
//      }
//      System.out.println(set);
      
      SortedSet<Integer> set = new TreeSet<>(list);
      System.out.println(set.first());
      System.out.println(set.last());
      System.out.println(set.headSet(30));
      System.out.println(set.tailSet(30));
      System.out.println(set.subSet(10, 40));
      System.out.println(set.comparator());
	}
}
