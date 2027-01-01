package com.kodewala.strings;

class AccountMgmt // This class can not become parent
{
	final int upi_limit 
	=1000;   //constant in java
	
	public final void doSomething1()
	{
		//some func.......andriod
		 upi_limit= 200;
		
	}
	public void doSomething2()
	{
		//some func.......andriod
	}
	
}

class Account extends  AccountMgmt
{
	//iphone
	//@Override
	public void doSomething2()
	{
		//some func.......iphone
	}
	private final void doSomething2(String m)
	{
		//some func.......iphone
	}
	public final void doSomething2(String m,int a)
	{
		//some func.......iphone
	}
}
public class Driver {

	public static void main(String[] args) 
	{
		

	}

}
