package com.arrays;
import java.util.*;
public class Rightovote {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		boolean status = vote();
		if(status) {
			System.out.println("The area applicable for muncipal elections");
		}
		else {
			System.out.println("The area is not applicable for muncipal elections");
		}
     
	}
	
	static boolean vote() {
		boolean status = false;
		 int[] age = {13,19,67,32,45,32,32,14,54,33,22,29,32,12,12,2,54,46,78,32,};
//	      int ages = 18;
//	      for(int i = 0;i<10;i++) {
//	    	  if(i%2==0){
//	    		  age[i] = ages += 2;
//	    	  }else{
//	    		  age[i] = ages -= 2;
//	    	  }
//	      }
	      int cnt = 0;
	     for(int i = 0;i<age.length;i++) {
	    	 if(age[i]>18) {
	    		 cnt+=1;
	    	 }
	     }
	     if(cnt>=100) {
	    	 status = true;
	     }
		return status;
	}

}
