package com.javaoperator;

public class testlogic {
	static int x = 5;
	static int y = 6;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
		System.out.println(x++ > --y && ++x < ++y);// --> 6 5

		System.out.println(++x > ++y || ++x < ++y);
		System.out.println("X value : " + x);
		System.out.println("Y value : " + y);
	}

}
