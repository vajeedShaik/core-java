package com.javaintro;

public class Test1 {
	static {
		System.out.println("static block executed");
		Test1 t = new Test1();
	}
	
//	static Test1 t = new Test1();
	
	public static void main(String[] args) {
		System.out.println("Main method started");
		Test1 t = new Test1();
	}
	

	
	{
		System.out.println("Instance block executed");
	}

	{
		System.out.println("Another instance object created");
	}
}
