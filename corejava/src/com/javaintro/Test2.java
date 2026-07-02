package com.javaintro;

public class Test2 {

	public static void main(String[] args) {
		System.out.println("Main method started");
		Hello();
		Test2 t2 = new Test2();
		t2.welcome();
		
	}
	
	public static void  Hello() {
		System.out.println("Hello to static method ");
	}
	
	void welcome() {
		System.out.println("welcome to the instance method");
	}

}
