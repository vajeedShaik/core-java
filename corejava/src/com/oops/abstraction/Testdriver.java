package com.oops.abstraction;

public class Testdriver {
	 public static void main(String[] args) {

	        Shape s;

	        s = new Circle();
	        System.out.println("Circle area: " + s.area());

	        s = new Rectangle();
	        System.out.println("Rectangle area: " + s.area());

	        s = new Triangle();
	        System.out.println("Triangle area: " + s.area());
	    }
	}


