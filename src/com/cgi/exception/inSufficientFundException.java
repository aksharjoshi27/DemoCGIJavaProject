package com.cgi.exception;

public class inSufficientFundException extends Exception {
	
	
	private double amount;

	public inSufficientFundException(double amount) {
		super();
		this.amount = amount;
	}
	

	public double getAmount() {
		return amount;
	}
	
}
