package com.languagefundametals;

public class Employee {
	
	byte eid = 101;
	char eg = 'A';
	int esalary = 100000;
	boolean estatus = true;
	byte eexperience = 10;
	byte eworkingdays = 5;
	long ephone = 8247830323L;
	short ebonous = 30000;
	static void edetails() {
		Employee e = new Employee();
		System.out.println(e.eid);
		System.out.println(e.eg);
		System.out.println(e.esalary);
		System.out.println(e.estatus);
		System.out.println(e.eexperience);
		System.out.println(e.eworkingdays);
		System.out.println(e.ephone);
		System.out.println(e.ebonous);
		
				
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		edetails();

	}

}
