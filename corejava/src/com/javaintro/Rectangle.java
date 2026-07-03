package com.javaintro;

public class Rectangle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Rectangle r = new Rectangle();
		r.caluculate();
		

	}
	
	void caluculate() {
		int bredth = 20;
		int lenght = 30;
		int area = bredth*lenght ;
		int perimeter = 2*(bredth+lenght);
		System.out.println("the area of the rectangle : " + area);
		System.out.println("the permieter of the rectangle : " + perimeter);
	}

}
