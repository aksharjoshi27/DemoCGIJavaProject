package com.cgi.exception;

public class InvalidInputException extends Exception {
	
	private String input;
	
	public InvalidInputException(String input) {
		super("Invalid input: " + input);
		this.input = input;
	}
	
	public String getInput() {
		return input;
	}
	
}
