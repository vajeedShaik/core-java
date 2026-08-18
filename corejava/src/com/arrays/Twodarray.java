package com.arrays;

public class Twodarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        int[][] numbers = new int[3][3];
        numbers[0][0] = 0;
        numbers[0][1] = 1;
        numbers[0][2] = 2;
        
        numbers[1][0] = 3;
        numbers[1][1] = 4;
        numbers[1][2] = 5;
        
        numbers[2][0] = 6;
        numbers[2][1] = 7;
        numbers[2][2] = 8;
        
        for(int[] arr :numbers) {
        	for(int a :arr) {
        		System.out.print(a + " ");
        	}
        	System.out.println();
        }
	}
	

}
