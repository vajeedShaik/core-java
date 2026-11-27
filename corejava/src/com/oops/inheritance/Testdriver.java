package com.oops.inheritance;

class Vehicle {
   int speed = 30;
    void display() {
    	System.out.println("The vehicle dispalyed");
    }
}

class Car extends Vehicle {
    int speed = 50;
    void show() {
    	System.out.println("The speed of the car is : " + speed);
    }
}

public class Testdriver {
    public static void main(String[] args) {
          Vehicle v1 = new Vehicle();
          v1.display();
          System.out.println(v1.speed);
          Car c1 = new Car();
          c1.display();
          c1.show();
          System.out.println(c1.speed);
          Vehicle v2 = new Car();
          v2.display();
          System.out.println(v2.speed);
        
    }
}