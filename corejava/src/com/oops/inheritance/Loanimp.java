package com.oops.inheritance;
import java.util.*;
public class Loanimp implements Loan{
	 static Scanner sc = new Scanner(System.in);
	public double getsalary() {
		System.out.println("Enter your salary");
		double sal = sc.nextDouble();
		return sal;
	}
	
	public int getage() {
		System.out.println("Enter your age");
		int age = sc.nextInt();
		return age;
	}
	
	public int getcibil(){
		System.out.println("Enter your cibil score");
		int cibil = sc.nextInt();
		return cibil;
	}
	
	public double getroi() {
		double roi = 8.5;
		int cibil = getcibil();
		if(cibil>=300&&cibil<=599) {
			System.out.println("(Poor): Shows a history of missed payments or defaults; loan and credit card approvals are very difficult.");
			roi += 5.0;
		}
		else if(cibil>=600&&cibil<=649) {
			System.out.println("(Doubtful/Fair): Lenders see high risk; approvals are hard to get and may carry high interest rates.");
			roi += 4.0;
		}
		else if(cibil>=650&&cibil<=699) {
			System.out.println("(Fair/Average): Shows fair credit behavior; loans are possible but terms may be strict.");
			roi += 3.0;}
		else if(cibil>=700&&cibil<=749) {
				System.out.println("(Good): Shows positive credit history; lenders view you favorably for most credit products..");
				roi += 2.0;}
		else if(cibil>=750&&cibil<=900) {
			System.out.println("Excellent): Reflects strong financial discipline; gives you the highest chance of quick approvals and low interest rates.");
			roi += 1.0;}
		else {
			System.out.println("Invalid cibil score");
			roi += 10.0;
		}
		return roi;
	}

	
	
	public boolean isphonevalid() {
		    System.out.print("Enter phone number: ");
		    String phone = sc.next();
		    return phone.matches("[6-9]{1}[0-9]{9}");
	}
	public boolean isadhar() {

	    System.out.print("Enter adharcard number: ");
	    String adhar= sc.next();
	    return adhar.matches("[1-9]{1}[0-9]{11}");
}
	public boolean ispan() {

	    System.out.print("Enter pancard number: ");
	    String pan = sc.next();
	    return pan.matches("[A-Z]{5}[1-9]{4}[A-Z]{1}");
}


}
