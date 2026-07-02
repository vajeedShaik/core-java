package com.javaintro;

public class Test4 {
	
	@Override
	protected void finalize()  {
		System.out.println("objects are destoryed");
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("main method running");
		
		Test4 len = new Test4();
		System.out.println(len);
//		System.out.println(len.hashCode());
//		int a = 0x1dbd16a6;
//		System.out.println(a);
		
		Test4 dell = new Test4();
		System.out.println(dell);
		
		Test4 asc = new Test4();
		System.out.println(asc);
//		
//		len = null;
//		dell = null;
		
		System.gc();
		
		System.out.println(len);
		System.out.println(dell);
		System.out.println(asc);

	}
	
	

}
