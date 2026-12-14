package com.semanticsquare.oop;

public class Editor extends Staff {
	
	@Override
	void printUserType(){
		System.out.println("User is Editor");
	}

	
	void approveReview() {
		System.out.println("approved");
	}
}
