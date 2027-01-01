package com.kodewala.sb;

public class Driver {

	public static void main(String[] args) {
		
		StringBuilder sb = new StringBuilder("Kodewala");  //mutables
		for(int i = 0 ; i < 10 ; i++)
		{	
		sb.append(" Academy" + i); //same object is being modified. no new object is created
		}
		System.out.println(sb);
		

	}

}
