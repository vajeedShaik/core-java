package com.languagefundametals.constructors;

public class Product3 {
	String name;
	String model;
	double price;
	Product3(){
		this("wazee","fatty");
	}
	Product3(String name, String model){
		this("assu","slim",30000);
	}
	Product3(String name, String model, double price){
		 this.name = name;
		 this.model = model;
		 this.price = price; 
		
	}
	
	void show() {
		System.out.println("The name : " + name);
		System.out.println("The model : " + model);
		System.out.println("The price : " + price);
		}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Product3 p = new Product3();
//		p.show();
		
//
	}
}
class Mobile extends Product3 {
  Mobile(){
	  super();
  }
	  
	 Mobile(String name, String model, double price){
		super(name,model, price);
	 }
	public static void main(String[] args) {
		Mobile m = new Mobile();
	   m.show();
	    Mobile m1 = new Mobile("vajeed","fatty",200000);
	    m1.show();
	}
}

