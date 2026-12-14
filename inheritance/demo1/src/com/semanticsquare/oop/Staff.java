package com.semanticsquare.oop;

public class Staff extends User {
    @Override
    public void postAReview() {
//        saveWebLink();
        System.out.println("Staff: posting a review...");
    }
    
    @Override
    void printUserType(){
		System.out.println("User Staff");
	}
}