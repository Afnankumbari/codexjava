package com.kodewala.string;

public class Driver 
{
	public static void main(String[] args) {
		
		String s1 = "kodewala";  //scp
		String s2 = "Academy";   //scp
		
		String s3 = new String ("academy");  // Heap + Scp
		
		System.out.println(s3.equals(s2)); //false
	}

}
