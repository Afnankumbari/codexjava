package com.kodewala.string;

public class Driver {

	public static void main(String[] args) {
		
//			String s1 = "Java";
//			String s2 = "Java";
//			
//			System.out.println(s1 == s2);    //true
//			System.out.println(s1.equals(s2)); //true
			
			
			
//			String s1 = "Java";
//			String s2 = new String("Java");
//			
//			System.out.println(s1 == s2);   //false
//			System.out.println(s1.equals(s2)); //true
		
		
//		String s1 = new String("Java");
//		String s2 = new String("Java");
//		String s3= "Java";
//		
//
//		System.out.println(s1 == s2); //false
//		System.out.println(s2 == s3);  //false
//		System.out.println(s1.intern() == s3); //true
//		
		
		/*
		 * How intern() Works Calling str.intern() checks whether a String with the
		 * exact same content already exists in the String Constant Pool (SCP) [56:18]:
		 * 
		 * If it ALREADY exists in SCP: Returns the reference to that existing SCP
		 * object.
		 * 
		 * If it does NOT exist in SCP: Adds/copies it into SCP and returns the SCP
		 * reference.
		 * 
		 * Why intern() Matters (Clearing the Common Interview Confusion): Candidates
		 * often think new String() already puts a copy in SCP, so they wonder why
		 * intern() exists. The real use case is runtime-generated Heap strings (from
		 * .concat() or runtime +), which do NOT automatically exist in SCP—calling
		 * .intern() lets you pull them from the pool and save memory
		 */
		
//		String s = "Kodewala";
//
//		s.concat(" Academy");
//
//		System.out.println(s);  //Kodewala
//		
		
//		String s = "Kodewala"; //scp
//		System.out.println(System.identityHashCode(s));
//		String s1 = s;         //s1 = kodewala
//		System.out.println(System.identityHashCode(s1));
//
//		s = s.concat(" Academy");
//		System.out.println(System.identityHashCode(s));
//
//		System.out.println(s); kodewala Academy
//		System.out.println(s1);  kodewala
//		System.out.println(s == s1); false
//		
		
//		String s1 = "Java";
//		String s2 = "Ja" + "va";
//
//		System.out.println(s1 == s2);//true
//		
		
//		String s1 = "Java";
//		final String s2 = "Ja";
//		String s3 = s2 + "va";
//
//		System.out.println(s1 == s3); //true
		
//		String s1 = "Java";
//		String s2 = s1.concat("");
//
//		System.out.println(s1 == s2); //true
		
		String s1 = "Java";
		String s2 = "JAVA";

		System.out.println(s1 == s2); //false
		System.out.println(s1.equals(s2));//false
		System.out.println(s1.equalsIgnoreCase(s2));//true
	}

}
