package com.java8features;

interface imp1{
	public abstract void hello();
}

interface imp2 {
	public abstract void sum(int a , int b);
}

interface imp3{
	public String fullname(String fname, String lname);
}

	
public class Testlambdademo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      imp1 i =  () -> {
  		System.out.println("a new lamda expression");
  	
  		
      };
      i.hello();
      imp2 i1 = (a,b) -> {
    	  System.out.println(a+b);
      };
      
      i1.sum(10,20);
      
 
	
	imp3 i2 = (f,l) -> {
	    return "full name is " + f + " " +l;
	};
	System.out.println((i2.fullname("Shaik", "vajeed")));
	}
}
