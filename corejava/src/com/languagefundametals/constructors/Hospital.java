package com.languagefundametals.constructors;

public class Hospital {
	static int roomno = 100;
	String patientname;
	int age;
	int chargeperday;
	int stayeddays;
	int totalbill;
	
	public Hospital(String patientname, int age, int chargeperday, int stayeddays) {
		this.patientname = patientname;
		this.age = age;
		this.chargeperday = chargeperday;
		this.stayeddays = stayeddays;
	}
	
	void hosiptalbill() {
		int totalbill = chargeperday*stayeddays;
		roomno ++;
	}
	
	void displaydetails() {
		System.out.println("The room no : " + roomno);
		System.out.println("The patient name is : " + patientname);
		System.out.println("The age of patient is : " + age);
		System.out.println("The chargeperday is : " + chargeperday);
		System.out.println("The stayeddays is : " + stayeddays);
		System.out.println("The total bill of this patient is : " + totalbill );
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Hospital h = new Hospital("vajeed",18,2000,2);
		h.displaydetails();

	}

}
