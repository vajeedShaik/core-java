package com.javaintro;

public class Count {
	static int count = 0;
	
	void total(){
		count ++;
	}
	public static void main(String[] args) {
		Count c1 = new Count();
		c1.total();
		Count c2 = new Count();
		c2.total();
		Count c3 = new Count();
		c3.total();
		Count t = new Count();
		System.out.println("the total objects are " + t.count);
	}

}
