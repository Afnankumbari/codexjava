package com.kodewala.switch2;

import java.util.Scanner; 

public class Driver {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("WELCOME TO THE SHOP");
		System.out.println("Enter the item you want to buy");
		String item = sc.nextLine();
		
		System.out.println("Enter the Amount");
		double amount = sc.nextDouble();
		
		Discount discount = new Discount();
		double finalDiscountt = discount.getDiscount(item ,amount);
		
		 amount = amount - finalDiscountt;
		 if(finalDiscountt>0)
		 {
			 System.err.println("Your discount is applied: "+ finalDiscountt );
			 

		 }

			System.out.println("Your final amount to be paid : "+ amount);
	}

}
