package com.oops.abstraction;
import java.util.*;
public abstract class Shape {

	abstract double area();
}

class Circle extends Shape{
	Scanner sc = new Scanner(System.in);
   double area() {
	   System.out.println("Enter the radius: ");
		double radius = sc.nextDouble();
		return Math.PI*radius*radius;
  } 
}
class Rectangle extends Shape{
		Scanner sc = new Scanner(System.in);
	   double area() {
		   System.out.println("Enter the length: ");
			double length = sc.nextDouble();
			System.out.println("Enter the height: ");
			double height = sc.nextDouble();
			return length*height;
	  }
}
class Triangle extends Shape{
		Scanner sc = new Scanner(System.in);
		   double area() {
			   System.out.println("Enter the length: ");
				double length = sc.nextDouble();
				System.out.println("Enter the base: ");
				double base = sc.nextDouble();
				return 0.5*length*base;
		  }
}
		   

			   

	
