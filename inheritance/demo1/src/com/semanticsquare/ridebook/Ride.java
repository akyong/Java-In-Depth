package com.semanticsquare.ridebook;

public class Ride {
	String pickUp;
	double distance;
	
	double fare;
	String driver;
	
	public String pickUp() {
		return pickUp;
	}
	
	public double distance() {
		return distance;
	}
	
	public void setFare(double fare) {
		this.fare = fare;
	}
	
	public double getFare() {
		return fare;
	}
	
	public void setDriver(String driver) {
		this.driver = driver;
	}
	
	public String getDriver()
	{
		return driver;
	}
	
	public double calculateBaseFare() {
		return 0;
	}

}
