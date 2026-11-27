package com.collections.list;

import java.util.ArrayList;
import java.util.Collection;

public class Testcollection1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Collection<Integer> c = new ArrayList<>();
		
		c.add(10);
		c.add(20);
		c.add(30);
		c.add(40);
		c.add(50);
		c.add(60);
		c.add(70);
		c.add(80);
		c.add(90);
		c.add(100);
		
//		System.out.println(c);
		
		Collection<String> name = new ArrayList<>();
		
//		name.add("vajeed");
//		name.add("wajeed");
//		name.add("eajeed");
//		name.add("jajeed");
//		name.add("iajeed");
//		name.add("oajeed");
//		name.add("pajeed");
//		name.add("xajeed");
//		name.add("dajeed");
//		name.add("najeed");
		
//		System.out.println(name);
		
		Collection<Object> all = new ArrayList<>();
		
		all.addAll(c);
		all.addAll(name);
		c.clear();
		System.out.println(all);
		System.out.println(all.containsAll(name));
		

	}

}
