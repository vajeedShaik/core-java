package com.oops.encapsulation;
import java.util.*;
public class Getshoopingdetails {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
      ShoppingCart s = new ShoppingCart();
      String userresponse;
      System.out.println("**************************welcome to vajeed Mart!!***************************");
      do {
          System.out.println("Do you want to add or remove an item? (add/remove)");
          String userchoice = sc.next();

          if (userchoice.equalsIgnoreCase("add")) {

              s.additem();
              System.out.println("-------------------------");
             

          }
          else if (userchoice.equalsIgnoreCase("remove")) {
              s.removeitem();
              System.out.println("-------------------------");
          }
          else {

              System.out.println("Invalid choice");
          }

          System.out.println("Do you want to continue? (yes/no)");
          userresponse = sc.next();

      } while (userresponse.equalsIgnoreCase("yes"));

      System.out.println("The final left over item count in the cart is : " + s.getcartnumber());
      System.out.println("The final amount of the items in the cart is : " + s.getcartamount());
      
      System.out.println("**************************Thankyou for choosing vajeed Mart!!***************************");
	}
	

		
	
}
