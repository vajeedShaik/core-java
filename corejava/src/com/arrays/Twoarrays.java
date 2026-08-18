package com.arrays;

import java.util.Arrays;

public class Twoarrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     int[] a1 = {10,20,30};
     int[] a2 = {40,50,60,70,80,90,100};
     int[] a3 = new int[a1.length + a2.length];
     
     for(int i = 0; i < a1.length; i++) {
    	 a3[i] = a1[i];
     }
     for(int i = 0;i<a2.length;i++) {
    	 a3[a1.length + i] = a2[i];
     }
     
     System.out.println(Arrays.toString(a3));
	}

}
