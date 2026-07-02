package com.javaintro;

public class Hello {

	public static void main(String[] args) throws ClassNotFoundException{
		// TODO Auto-generated method stub
		System.out.println("The class folder started");
		
		Class.forName("java.lang.System");
		Class.forName("java.lang.String");
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		System.out.println("The class has ended");
		
		

	}

}
