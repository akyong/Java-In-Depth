package com.semanticsquare.ridebook;

public class CarRide extends Ride {
	
	CarRide(String pickUp, double distance){
		this.pickUp = pickUp;
		this.distance = distance;
	}
	
	public double calculateBaseFare() {
		return distance * 10;
	}

}
