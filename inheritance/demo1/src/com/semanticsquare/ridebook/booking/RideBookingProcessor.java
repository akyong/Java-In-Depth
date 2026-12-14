package com.semanticsquare.ridebook.booking;

import com.semanticsquare.ridebook.Ride;

public class RideBookingProcessor {
	
	public static boolean processRide(Ride ride) {
		
		double fare = ride.calculateBaseFare();
		double tax = 0.1;
		fare += fare * tax;
		
		String driver = getNearestDriver(ride.pickUp());
		
		ride.setFare(fare);
		ride.setDriver(driver);
		
		return true;
	}
	
	static String getNearestDriver(String pickUp) {
		return "Bobby";
	}
	

}
