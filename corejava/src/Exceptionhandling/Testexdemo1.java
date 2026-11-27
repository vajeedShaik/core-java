package Exceptionhandling;

import java.util.Scanner;

public class Testexdemo1 {

	public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
       String s = null;
       try {
    	   System.out.println(s.length());
       }
       catch(NullPointerException ne) {
    	   System.out.println("it throws the nullpointerexception");
       }
       finally {
    	   System.out.println("its final");
       }
	}

}
