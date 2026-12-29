package com.kodewala.obj4;

public class Banking extends Object
{
	
	String accountNo;
	String pin;
	int amount;
	String otp;
	
	
	public Banking(String _accountNo, String _pin, int _amount) 
	{
		this.accountNo = _accountNo;
		this.pin = _pin;
		this.amount = _amount;
	}


	public Banking(String _otp, int _amount, String _accountNo) 
	{
		this.otp = _otp;
		this.amount = _amount;
		this.accountNo = _accountNo;
	}
	
	
	
	
	

}
