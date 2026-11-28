package com.java8features;

interface imp1{
	public abstract void hello();
}


	
public class Testlambdademo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      imp1 i =  () -> {
  		System.out.println("a new lamda expression");
  	
      };
      i.hello();
	}

}
