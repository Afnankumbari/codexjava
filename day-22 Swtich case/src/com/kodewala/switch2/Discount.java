package com.kodewala.switch2;

public class Discount 
{
   double getDiscount(String item  , double amount)
   {
	 double discount = 0.0;
	 
	 if(amount > 1000 && item != null)
	 {
		 switch (item.toLowerCase()) 
		 {
		 case "gold" :
			 discount = (amount * 20)/100;
			 System.err.println("You will get 20% of discount");
			 break;
			 
		 case "silver" :
			 discount = (amount * 10)/100;
			 System.out.println("you will get 10% of discount");
			 break;
			 
		 case "regular" :
			 discount = (amount * 5)/100;          //discount = (double) amount * 0.2;
			 System.err.println("you will get 5% of discount");
			 break;
			 
	default :
		System.err.println("Enter the correct input");
			break;
		 }
		 
		 if(discount>2500)
		      discount = 2500;
		 
		}
	 
	 return   discount;
	 
   }

}
