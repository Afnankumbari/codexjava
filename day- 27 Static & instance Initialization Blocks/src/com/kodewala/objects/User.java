package com.kodewala.objects;

public class User 
{
	String userName;
	String userId;
	String mobileNumber;
	
	//static block will get executed just after the class loading 
	
	
	public User(String userName, String userId, String mobileNumber) 
	{
		super(); //either super or this
		System.out.println("User.User()(String userName, String userId, String mobileNumber) ..Constructor");
		this.userName = userName;
		this.userId = userId;
		this.mobileNumber = mobileNumber;
	}
	
	
	{
		System.out.println("i am in Instance block");
	}
	static 
	{
		System.out.println("i am in static block");
	}
}
