package com.chaitrali.SkyReserveSystem;

import java.util.Scanner;

public class FlightFunctions {
	static String source;
	static String destination;
	static String airlineName;
	static byte noOfPassengers;
	static double ticketPrice = 3499.50;
	static double bookingPrice, finalTicketPrice;
	static boolean bookingStatus = false;
	static String passengerCategory;
	static double discount = 0.0;
	
	static void setBookingDetails() {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Please enter the Airline Name, Source, Destination :");
		airlineName = sc.next();
		source = sc.next();
		destination = sc.next();
		
		System.out.println("The ticket price is : "+ticketPrice);
		System.out.println("Please enter the no of passengers :");
		noOfPassengers = sc.nextByte();
		
		System.out.println("Please enter the Passenger Category as 'regular' or 'student' or 'armed forces' ? ");
		sc.nextLine();
		passengerCategory = sc.nextLine();
		bookingPrice = noOfPassengers * ticketPrice;
		bookingStatus = true;
		System.out.println("Thank you for providing details.");
		
		sc.close();
	}
	
	static double calculateFinalTicketFare(double percent) {
		discount = percent;
		double amountToPay = bookingPrice - bookingPrice * discount / 100;
		return amountToPay;
	}
	
	static void displayBookingInformation() {
		System.out.println("\n***********************************");
		System.out.println("Your flight booking details are as follows : ");
		System.out.println("Airline Name : " + airlineName);
		System.out.println("From : " + source);
		System.out.println("To : " + destination);
		System.out.println("No Of Passengers : " + noOfPassengers);
		System.out.println("After " + discount + "% discount, The Total Booking Amount In Rs. " + finalTicketPrice);
	}
	
	public static void main(String[] args) {
		setBookingDetails();
		
		finalTicketPrice = calculateFinalTicketFare(5.0);
		System.out.println("You need to pay Rs. "+finalTicketPrice);
		
		bookingStatus = true;
		System.out.println("Your Booking is Confirmed..!!");
		
		displayBookingInformation();
	}

}
