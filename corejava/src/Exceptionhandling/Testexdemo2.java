package Exceptionhandling;

import java.util.Scanner;
//Develop a Java program to process a passenger booking.
//The system receives:
//Passenger ID and age as String
//Seat number as String
//Number of passengers
//Passenger details in an array
//Different passenger data using Object[]
//Perform these operations using multiple separate try-catch blocks:
//Convert passenger ID and age to numbers.
//Calculate average baggage: Total Baggage / Number of Passengers.
//Search a passenger using an array index.
//Cast an Object value to the expected type.
//Perform an operation on passenger data that may be null.
//Calculate booking average: Total Amount / Number of Seats.
//Handle: NumberFormatException, ArithmeticException, ArrayIndexOutOfBoundsException, StringIndexOutOfBoundsException, ClassCastException, and NullPointerException.
//Condition: Use separate try-catch blocks and ensure the program continues after an exception.

public class Testexdemo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the passenger id");
		String passengerid = sc.next();
		
		System.out.println("Enter the passenger age");
		String passengerage = sc.next();
		
		System.out.println("Enter the passenger seatno");
		String seatno = sc.next();
		
		System.out.println("Enter the total no of passengers");
		int totalpassengers = sc.nextInt();
		
		String[] passengers = {"vajeed","shafiq","ali","waheed","rashid"};
		
		Object[] passengerdata = {"vajeed",21,"Male","hyderabad" ,23};
		try {
			int pid = Integer.parseInt(passengerid);
			int page = Integer.parseInt(passengerage);
			
			System.out.println("The passenger id is : " + pid);
			System.out.println("The passenger age is : " + page);
		}
		catch(NumberFormatException ne){
			System.out.println("Invalid id or age");
			
		}
		try {
			System.out.println("Enter the totalbagge weight");
			double baggaeweight = sc.nextDouble();
			
			double avgweight = baggaeweight/totalpassengers;
			
			System.out.println("The total avgweight : " + avgweight);
				
			}
		catch(ArithmeticException ae) {
			System.out.println("Might be wrong input at totalpassengers please check");
		}
		
		  try {

	            System.out.println("\nEnter passenger index:");
	            int index = sc.nextInt();

	            System.out.println("Passenger: " + passengers[index]);

	        } catch (ArrayIndexOutOfBoundsException e) {

	            System.out.println("Invalid passenger index.");

	        }
		
		

	}

}
