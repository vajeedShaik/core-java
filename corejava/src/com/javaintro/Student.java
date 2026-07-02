package com.javaintro;

public class Student {
	int sid = 101;
	String sname = "vajeed";
	
	static int cid = 222;
	static String cname= "vcube";
	
	public static void main(String[] arg) {
		
		cid = 333;
		cname = "vss";
		System.out.println(Student.cid);
		System.out.println(Student.cname);
		
		
	
		Student vajeed = new Student();
		vajeed.sid = 202;
		vajeed.sname = "wazi";
		System.out.println(vajeed.sid);
		System.out.println(vajeed.sname);	
		
	}

}
