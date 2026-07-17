package com.languagefundametals.methods;
import java.util.Scanner;
import java.math.*;
 
public class Returingargument {
	 int arearect(int l , int b) {
		 return l*b;
	 }
	int areasqaure(int side) {
		return side*side;
	}
//	double areacircle(double r) {
//		return Math.PI*(r*r);
//	}
      void main(String[] args) {
    	  Scanner sc = new Scanner(System.in);
    	  int lenght = sc.nextInt();
    	  int bredth = sc.nextInt();
    	  int side = sc.nextInt();
//    	  double r = sc.nextDouble();
    	  
   
    	  System.out.println("The area of the rectangle : " +  arearect(lenght,bredth));
    	  System.out.println("the area of the square is: " + areasqaure(side));
//    	  System.out.println("the sphere of the circle is: " + areacircle(r));
      }
}
