package com.dsa;
import java.util.Arrays;
public class Bubblesort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        int[] arr = {90,56,34, 21,65,34,87,64,47,89};
        System.out.println("Array before swaps  "+ Arrays.toString(arr));
        for(int i = 0;i<arr.length-1;i++) {
        	boolean flag = false;
        	for(int j = 0;j<arr.length-1-i;j++) {
        		if(arr[j]>arr[j+1]) {
        			int temp = arr[j];
        			arr[j] = arr[j+1];
        			arr[j+1] = temp;
        			flag = true;
        		}
        	}
        	if(!flag) {
        		break;
        	}
        }
        System.out.println("Array after swaps " + Arrays.toString(arr));
	}

}
