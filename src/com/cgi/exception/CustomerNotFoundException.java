package com.cgi.exception;

public class CustomerNotFoundException extends Exception {
	
	private int customerId;

	public CustomerNotFoundException(int customerId) {
		super("Customer with ID " + customerId + " does not exist.");
		this.customerId = customerId;
	}

	public int getCustomerId() {
		return customerId;
	}
}
