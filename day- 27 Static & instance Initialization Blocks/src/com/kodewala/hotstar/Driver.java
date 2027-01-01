package com.kodewala.hotstar;

import com.kodewala.hotstar.user.User;

public class Driver {

	public static void main(String[] args) {
		
		
		
		for(int i = 0; i < 109000; i++ )
		{
			User user = new User("guest", "free");
		}
		
		/*
		 * User u1 = new User("guest", "free"); 
		 * User u2 = new User("guest", "free");
		 * User u3 = new User("guest", "free");
		 * 
		 * User u6 = new User("guest", "free"); 
		 * User u7 = new User("guest", "free");
		 * User u8 = new User("guest", "free");
		 * 
		 * 
		 * User u4 = new User("Kodewala", "Kw123", "Paid"); 
		 * User u5 = new User("Kodewala Academy", "Kw546", "Paid");
		 */
		
		System.out.println("Total live Users are : "+ User.liveUserCount);
	}

}
