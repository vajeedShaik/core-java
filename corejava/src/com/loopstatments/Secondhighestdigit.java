package com.loopstatments;
import java.util.*;
public class Secondhighestdigit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       Scanner sc = new Scanner(System.in);
       System.out.println("Enter the number: ");
       int n = sc.nextInt();
       int max2 = Secondh(n);
       System.out.println("The second highest digit is : " + max2);
      
	}
	
	static int Secondh(int n) {
		int max2 = 0;
		int max = 0;
		while(n>0) {
			int r = n%10;
			if(r>max) {
				max2 = max;
				max = r;
			}else if(max > r && r > max2) {
				max2 = r;
			}
			n/=10;
		}
		return max2;
	}
   
}
