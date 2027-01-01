package com.kodewala.string;

public class Main 
{
	public static void main(String[] args) 
	{
		String s2 = new String("Java");
		s2 =s2.intern();
		String s1 = "Java";
		System.out.println(s1 == s2 );
		
//		String s3 = new String("Ja") + new String("va");
//		s3.intern();
//		String s4 = "Java";
//		System.out.println(s3 == s4 );
		
	}

}
