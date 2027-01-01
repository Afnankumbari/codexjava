package com.kodewala.string;

public class Driver4 
{
	public static void main(String[] args) 
	{
		
	//	String s1 = "This " + "is from" + " Kodewala Academy Banaglore";
		
		String s1 = "This is from kodewala Academy Bangalore";
				
		System.out.println(s1);
		
		String s2 = "Kodewala"; //scp
		String s3 = " Academy"; //scp
		String s4 = s2 + s3;    //heap  + operator overloaded  --> new StringBuilder()
		System.out.println(s4);     
			
		String s5 = "Kodewala Academy"; //scp
			
		System.out.println(s4.intern() == s5); //false
	}

}
