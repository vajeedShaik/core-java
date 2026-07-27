package com.languagefundametals.constructors;

public class Product2 {
	String pname;
	double price;
	int quantity;
	double totalbill;
	
	public Product2() {
		this("pen",3000.0);
	}
	public Product2(String pname, double price) {
		this(pname,price,4);
	}
	
	public Product2(String pname, double price, int quantity) {
		this.pname = pname;
		this.price = price;
		this.quantity = quantity;
		this.totalbill = price*quantity;
	
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Product2 p = new Product2();
		p.show();
		
		Product2 p2 = new Product2("book",40000);
		p2.show();
		

	}
	void show() {
		System.out.println("The product name is: " + pname);
		System.out.println("The price of product is: " + price);
		System.out.println("The quantity of prodcut is: " + quantity);
		System.out.println("The totalbill of product is: " + totalbill);
		System.out.println("------------------********------------------");
	} 

}
