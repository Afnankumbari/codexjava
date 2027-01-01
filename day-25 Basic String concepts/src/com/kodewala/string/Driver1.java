 package com.kodewala.string;

public class Driver1 {

	public static void main(String[] args) 
	{
		
		String s3 = new String("Hello"); //scp + heap
				
		String s4 = s3.concat("World"); //scp + heap
		
		
		System.out.println(s3);
		System.out.println(s4);

	}

}
