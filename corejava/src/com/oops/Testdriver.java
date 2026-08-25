package com.oops;
public class Testdriver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     Emplyoee emp = new Emplyoee();
//     System.out.println(emp.eid);
//     System.out.println(emp.ename);
//     System.out.println(emp.esalary);
     emp.setEid(18);
     emp.setEname("Vajeed");
     emp.setEsalary(-4);
     System.out.println(emp.getEid());
  System.out.println(emp.getEname());
   System.out.println(emp.getEsalary());
	}

}
