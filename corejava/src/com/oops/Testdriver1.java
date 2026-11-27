package com.oops;

public class Testdriver1 implements Cloneable{
	int eid = 101;
	String ename = "vajeed";

	protected Object clone() throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		return super.clone();
	}

	public static void main(String[] args) throws CloneNotSupportedException{
		// TODO Auto-generated method stub
		   Testdriver1 t1 = new Testdriver1();

	        Testdriver1 t2 = (Testdriver1) t1.clone();

	        System.out.println(t1.eid);
	        System.out.println(t1.ename);

	        System.out.println(t2.eid);
	        System.out.println(t2.ename);
	}

}
