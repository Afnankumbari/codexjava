package com.kodewala.obj2;

public class Amazon {

	String name;
	String userId;
	String product;
	int amount;
	public static int deliveryCharge = 40;

	public Amazon(String _name, String _userId, String _product, int _amount) {

		this.name = _name;
		this.userId = _userId;
		this.product = _product;
		this.amount = _amount;
	}

}
