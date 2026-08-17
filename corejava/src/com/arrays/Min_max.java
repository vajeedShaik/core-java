package com.arrays;

public class Min_max {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {20,32,112,43,1,3,45,3,26,74,530,10990,31,311,2911};
		int min = arr[0];
		int max = arr[0];
//		for(int a:arr) {
//			if(a<min) {
//				min = a;
//			}else if(a>max) {
//				max = a;
//			}
//		}
		
		for(int i = 0;i<arr.length;i++) {
			if(arr[i] < min)
				min = arr[i];
			else if(arr[i] > max)
				max = arr[i];
		}
		System.out.println("The min number in the array is : "+ min );
		System.out.println("The max number in the array is : "+ max );
		
		

	}

}
