package com.semanticsquare.ridebook;

public class AutoRide extends Ride {
	
	AutoRide(String pickUp, double distance){
		this.pickUp = pickUp;
		this.distance = distance;
	}
	
	public double calculateBaseFare() {
		return distance * 8;
	}
}
