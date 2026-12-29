package com.kodewala.String1;

public class Driver {
	public static void main(String[] args) {
		
		String s1 = "kodewala";
		
		String s2 = new String("Academy");
		
		System.out.println(s1==s2);
		
		String s3 = new String("Kodewala");
		
		
		System.out.println(s1 == s3);
		
		String s4 = "Academy";
		
		System.out.println(s2 == s4 );
		
		System.out.println(s2.charAt(3));
		
	    System.out.println(System.identityHashCode(s2));
	    System.out.println(System.identityHashCode(s4));
	    
	    

		System.out.println(s2 == s4);
		System.out.println(s2.equals(s4));

		System.out.println(s2.intern() == s4);
		System.out.println(s4 == "Academy");

		System.out.println(System.identityHashCode(s2));
		System.out.println(System.identityHashCode(s4));
		System.out.println(System.identityHashCode(s2.intern()));
		System.out.println(System.identityHashCode("Academy"));
		
	}

}
