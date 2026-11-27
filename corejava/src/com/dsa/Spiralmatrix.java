package com.dsa;

import java.util.Scanner;

public class Spiralmatrix {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number of rows: ");
		int rows = sc.nextInt();
		System.out.println("Enter the number of colums: ");
		int cols = sc.nextInt();
	  int[][] arr = new int[rows][cols];
	  
	  for(int i = 0 ; i < rows; i++) {
		  for(int j = 0; j< cols; j++) {
			  arr[i][j] = sc.nextInt();
		  }
	  }
	  
//	  for(int i = 0 ; i < rows; i++) {
//		  for(int j = 0; j< cols; j++) {
//			  System.out.print(arr[i][j] + " ");
//		  }
//		  System.out.println();
//	  }
//	  
	  int n = arr.length;
	  int m = arr[0].length;
	  
	  int top= 0;
	  int bottom = n-1;
	  int left = 0;
	  int right = m-1;
	  
	  while(top<=bottom && left <= right ) {
		  // left to right
		  for(int i = left; i < right+1;i++) {
			  System.out.print(arr[top][i] + " ");
		  }
		  top ++;
		  // top to bottom
		  for(int i = top; i < bottom+1;i++) {
			  System.out.print(arr[i][right] + " ");
		  }
		  right --;
		  if(top <= bottom) {
			  // right to left 
			  for(int i = right; i > left -1;i--) {
				  System.out.print(arr[bottom][i] + " ");
			  }
			  bottom --;
		  }	
		  if(left <= right) {
			  // bottom to top  
			  for(int i = bottom; i > top -1;i--) {
				  System.out.print(arr[i][left] + " ");
			  }
			  left ++;
		  }	
	  }
	  
  }
}
