package com.semanticsquare.ridebook;

import com.semanticsquare.ridebook.booking.RideBookingProcessor;

public class RideBookingService {
	
	private static void displayRideDetails(Ride ride) {
		System.out.println("\n== Ride Confirmed ==");
		System.out.println("Fare		: "+ride.getFare());
		System.out.println("Driver		: "+ride.getDriver());
		System.out.println("Pick Up		: "+ride.pickUp());
		System.out.println("Distance	: "+ride.distance());
	}
	
	public static void main(String[] args) {
		
		Ride ride = new CarRide("15 King Street", 15.0);
		boolean confirmRide = RideBookingProcessor.processRide(ride);
		
		if(confirmRide) displayRideDetails(ride);
		
		ride = new BikeRide("10 St. University Street",15.0);
		confirmRide = RideBookingProcessor.processRide(ride);
		if(confirmRide) displayRideDetails(ride);

		
		ride = new AutoRide("10 St. Mary's Driver",15.0);
		confirmRide = RideBookingProcessor.processRide(ride);
		if(confirmRide) displayRideDetails(ride);
		
		
	}

}
