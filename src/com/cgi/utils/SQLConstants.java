/**
 * 
 */
package com.cgi.utils;

/**
 * 
 */
public class SQLConstants {
	
	public static final String INSERT_CUSTOMER = "INSERT INTO customer (customerid, customername, customeraddress) VALUES (?, ?, ?)";
	public static final String SELECT_CUSTOMER_BY_ID = "SELECT * FROM customers WHERE id = ?";
	public static final String UPDATE_CUSTOMER = "UPDATE customers SET name = ?, email = ?, phone = ? WHERE id = ?";
	public static final String DELETE_CUSTOMER = "DELETE FROM customers WHERE id = ?";
	public static final String SELECT_ALL_CUSTOMERS = "SELECT * FROM customers";
}
