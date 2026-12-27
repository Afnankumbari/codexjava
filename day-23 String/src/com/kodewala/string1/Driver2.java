package com.kodewala.string1;
import  java.lang.String;

	
	class Pizza{
	String game;
	
	
 public Pizza(String game) 
	{
		this.game = game;
	}
}
 public class Driver2 {

	public static void main(String[] args) {
	
		
		String firstName = "Afnan";
		String lastName = "Afnan";
		String accademy = "Indian";
		
		System.out.println("firstName == lastName " + (firstName == lastName)); 
		System.out.println("accademy == lastName " + (accademy == lastName));
		
		
		String s1 = "gokak";
		String s2 = "gokak";
		String s3 = "belagavi";
		
		System.out.println(s1 == s2);
		System.out.println(s1 == s3);
		System.out.println(s2 == s3);

		String s4 = new String("gokak");
		String s5 = new String("gokak");
		
		System.out.println(s4 == s5);
		System.out.println(s4.equals(s5));
		
		Egg p1 = new Egg("Gokak");
        Egg p2 = new Egg("Gokak");
        
        System.out.println(p1.equals(p2));

	}

 }
