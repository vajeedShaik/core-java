package com.Dailypractice;

public class StudentDay1 {
	int sid;
	String sname;
	String coursename;
	double fee;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		StudentDay1 s1 = new StudentDay1();
		s1.sid = 101;
		s1.sname = "vajeed";
		s1.coursename = "java";
		s1.fee = 30000;
		System.out.println("The student id is : " + s1.sid + "The student name is : " + s1.sname 
				+ "The student enrolled in course: " + s1.coursename + " The fee for course is : " + s1.fee);
		StudentDay1 s2 = new StudentDay1();
		s2.sid = 102;
		s2.sname = "wazid";
		s2.coursename = "sql";
		s2.fee = 30000.00;
		System.out.println("The student id is : " + s2.sid + "The student name is : " + s2.sname 
				+ "The student enrolled in course: " + s2.coursename + " The fee for course is : " + s2.fee);
		
		
       
	}

}
