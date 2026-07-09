package com.languagefundametals;
import java.math.BigInteger;
import java.math.BigDecimal;


public class Datatypetestdemo2 {
	Integer i = 10;
	Character c = 'A';
	String s = "hello";	
	StringBuilder sb = new StringBuilder("vucbe");
	StringBuffer sb1 = new StringBuffer("vcubesolutions");
	BigInteger b = new BigInteger("23456823438238");
	BigInteger b1 = new BigInteger("234568284657263928847438238");
	BigDecimal bd = new BigDecimal("23872338910981941748783989198874386389.891735171781");
	BigDecimal bd1 = new BigDecimal("23872338910981949784672521998471641816711748783989198874386389.891735171781");
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Datatypetestdemo2 t =new Datatypetestdemo2();
		System.out.println(t.i);
		System.out.println(t.c);
		System.out.println(t.s);
		System.out.println(t.sb);
		System.out.println(t.sb1);
		System.out.println(t.b);
		System.out.println(t.b1);
		System.out.println(t.b.add(t.b1));
		System.out.println(t.b.multiply(t.b1));
		System.out.println(t.bd);
		System.out.println(t.bd.add(t.bd1));
		System.out.println(t.bd.multiply(t.bd1));
		

	}

}
