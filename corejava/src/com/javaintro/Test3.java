package com.javaintro;

public class Test3 {
	
	@Override
	protected void finalize() throws Throwable {
		System.out.println("method removed or destoryed successfully");
	}


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		method1();
		System.gc();
		System.out.println("main method started");
		
		
	}
	
	static void method1() {
		Test3 t3 = new Test3();
		t3.method2();
		System.out.println("method 1 running");
		
		
	}
	
	void method2() {
		method3();
		System.out.println("method2 running");
	}
	
	void method3() {
		method4();
		System.out.println("method3 running");
	}
	
	void method4() {
		method5();
		System.out.println("method4 running");
	}
	
	static void method5() {
		System.out.println("method 5 running");
	}
	


} 