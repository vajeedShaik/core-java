package com.oops;

public class Emplyoee {

   private int eid;
   private String ename;
   private double esalary;
	
   public int getEid() {
	return eid;
}
   public void setEid(int eid) {
	this.eid = eid;
   }
   public String getEname() {
	return ename;
   }
   public void setEname(String ename) {
	this.ename = ename;
   }
   public double getEsalary() {
	return esalary;
   }
   public void setEsalary(double esalary) {
	   if(esalary>0) {
		   this.esalary = esalary;
	   }
	   }
	
  
}
