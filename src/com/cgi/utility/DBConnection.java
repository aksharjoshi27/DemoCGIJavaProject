/**
 * 
 */
package com.cgi.utility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * 
 */
public class DBConnection {
	
	/**
	 * 
	 */
	private static final String URL = "jdbc:mysql://localhost:3306/cgi_schema";
	private static final String USERNAME = "root";
	private static final String PASSWORD = "Pass@word1"; // Replace with your actual password
	
	public static Connection getConnection() throws SQLException {
		return DriverManager.getConnection(URL, USERNAME, PASSWORD);
	}
}
