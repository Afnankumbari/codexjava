package com.kodewala.string1;
import  java.lang.String;
import java.util.Objects;

	
	class Egg{
	String game;
	
	
 public Egg(String game) 
	{
		this.game = game;
	}


 @Override
 public int hashCode() {
	return Objects.hash(game);
 }


 @Override
 public boolean equals(Object obj) {
	if (this == obj)
		return true;
	if (obj == null)
		return false;
	if (getClass() != obj.getClass())
		return false;
	Egg other = (Egg) obj;
	return Objects.equals(game, other.game);
 }
 
 
 
}
 public class Driver3 {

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
