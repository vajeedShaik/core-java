package com.loops;
import java.util.*;
public class Multipication {
   static void mul(int n) {
	  int i = 1;
	   for(i=1;i<=10;i++) {
		   System.out.println(n +" * " + i + " = " + n*i);
	   }
   }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the  number for multiplication: ");
        int n = sc.nextInt();
        mul(n);
	}

}
