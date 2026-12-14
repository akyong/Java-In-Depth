package com.semanticsquare.ridebook;

public class BikeRide extends Ride {
	
	BikeRide(String pickUp, double distance){
		this.pickUp = pickUp;
		this.distance = distance;
	}
	
	public double calculateBaseFare() {
		return distance * 5;
	}

}
