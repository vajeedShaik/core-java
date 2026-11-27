package com.oops.encapsulation;
import java.util.*;

public class ShoppingCart {
	Scanner sc = new Scanner(System.in);
 private int cartno;
 private double cartamount;
 
  public void setcartno(int cartnumber) {
	  this.cartno = cartnumber;
  }
  
  public  void setcartamount(int cartamount) {
	  this.cartamount = cartamount;
  }

  public void additem() {
	  System.out.println("Enter the amount of the item: ");
	  double amount = sc.nextDouble();
	  cartno += 1;
	  cartamount +=  amount;
  }
  public void removeitem() {
	  System.out.println("Enter the amount of the item: ");
	  double amount = sc.nextDouble();
	  cartno -= 1;
	  cartamount -=  amount;
  }


public int getcartnumber() {
	return cartno;
}

public double getcartamount() {
	return cartamount;
}

}