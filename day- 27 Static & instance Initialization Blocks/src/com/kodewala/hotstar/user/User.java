package com.kodewala.hotstar.user;

public class User 
{
	String userId;
	String userName;
	String type;
	public static int liveUserCount = 0;
	
	public User(String userId, String userName, String type)
	{
		super();
		this.userId = userId;
		this.userName = userName;
		this.type = type;
		//liveUserCount = liveUserCount + 1;
	}
	
	public User(String userName, String type)
	{
		super();
		this.userId = userId;
		this.userName = userName;
		this.type = type;
		//liveUserCount = liveUserCount + 1; 
	}
	
	{
		liveUserCount = liveUserCount + 1;
	}
	

}
