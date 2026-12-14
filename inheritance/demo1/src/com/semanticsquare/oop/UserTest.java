package com.semanticsquare.oop;

public class UserTest {
	
	void printUserType(User u) {
			u.printUserType();
	}

    public static void main(String[] args) throws Exception {
        User staff = new Staff();
        User user = new User();
        User editor = new Editor();
        
//        UserTest ut =new UserTest();
//        ut.printUserType(staff);
//        ut.printUserType(user);
//        ut.printUserType(editor);
//        staff.postAReview();
//        staff.saveWebLink();
//
//        staff = new User();
//        editor.approveReview();
        editor.postAReview();
        editor.saveWebLink();

    }
}
