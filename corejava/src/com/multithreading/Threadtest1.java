package com.multithreading;

public class Threadtest1 extends Thread{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
		Threadtest1 t = new Threadtest1();
		t.start();
		for(int i = 0;i <=10;i++) {
			System.out.println("Main method: " + i);}
	}
	
	public void run() {
		for(int i = 0;i <=10;i++) {
		System.out.println("Thread run: " + i);}
	}

}