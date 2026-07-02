package com.javaintro;

public class Cricketer {
	
	int jersyno;
	String jesryname;
	
	static int countryid = 10;
	static String countryname = "india";
	
	public static void main(String[] args) {
		 Cricketer mahi = new Cricketer();
		 
		 mahi.jersyno = 07;
		 mahi.jesryname = "Mahendra singh dhoni";
		 mahi.display();
		
		
		Cricketer virat = new Cricketer();

		
		virat.jersyno= 18;
		virat.jesryname = "Virat kohli";
		virat.display();
//		System.out.println("object2 reference variable");
//		System.out.println("country id : " + countryid);
//		System.out.println("country name : " + countryname);
//		System.out.println("jersy id " + virat.jersyno);
//		System.out.println("jesry name : " + virat.jesryname);
		
		countryid = 101;
		countryname = "Bharat";
		Cricketer kl = new Cricketer();
		kl.jersyno = 01;
		kl.jesryname= "Lokesh Rahul";
		kl.display();
//		System.out.println("object3 reference variable");
//		System.out.println("country id : " + countryid);
//		System.out.println("country name : " + countryname);
//		System.out.println("jersy id " + kl.jersyno);
//		System.out.println("jesry name : " + kl.jesryname);
//		
		
			
	}
	
	void display(){
		System.out.println("object reference variable");
		System.out.println("country id : " + countryid);
		System.out.println("country name : " + countryname);
		System.out.println("jersy id " + jersyno);
		System.out.println("jesry name : " + jesryname);
		
	}
	
	

}
