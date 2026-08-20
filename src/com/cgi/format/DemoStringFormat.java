package com.cgi.format;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DemoStringFormat {

	public static String getCurrentDateTime() {

		LocalDateTime currentDateTime = LocalDateTime.now();

		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

		return currentDateTime.format(formatter);
	}

	public static void main(String[] args) {

		System.out.println("Current Date and Time: " + getCurrentDateTime());
	}
}