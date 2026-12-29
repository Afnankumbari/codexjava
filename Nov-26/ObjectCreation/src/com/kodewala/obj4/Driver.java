package com.kodewala.obj4;

public class Driver {

	public static void main(String[] args) 
	{
		//intialize the account no, pin , amount.
		Banking payment1 = new Banking("102154", "560021", 450000);
		
		Banking payment2 = new Banking("232565", "561223", 457555);
		
		
		//intialize the otp, amount, account no.
		Banking payment3 = new Banking("4588", 496566, "1222333");
		
		Banking payment4 = new Banking("6334", 355552, "1347555");

	}

}
