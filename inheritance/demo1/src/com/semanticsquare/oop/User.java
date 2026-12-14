package com.semanticsquare.oop;

public class User {
	
	void printUserType(){
		System.out.println("User");
	}
	
    public void saveWebLink() {
        System.out.println("User: saving web link...");
        postAReview();
    }

    public void postAReview() {
        System.out.println("User: posting a review...");
    }
//    public void approveReview() {
//		System.out.println("approved");
//	}

}
