/**
 *
 */
package com.cgi.dao;

import java.util.logging.Logger;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.cgi.bean.Customer;
import com.cgi.exception.CustomerNotFoundException;
import com.cgi.utility.DBConnection;

/**
 *
 */
public class CustomerDao {

	private static final Logger logger = Logger.getLogger(CustomerDao.class.getName());

	// =========================
	// ADD CUSTOMER
	// =========================
	public void addCustomer(Customer customer) throws Exception {

		String sql = "INSERT INTO customer " + "(customerid, customername, customeraddress) " + "VALUES (?, ?, ?)";

		try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

			stmt.setInt(1, customer.getCustomerId());
			stmt.setString(2, customer.getCustomerName());
			stmt.setString(3, customer.getCustomerAddress());

			stmt.executeUpdate();

			logger.info("Customer added successfully to the database.");

		} catch (SQLException e) {

			logger.severe("Error adding customer: " + e.getMessage());

			throw e;
		}
	}

	// =========================
	// UPDATE CUSTOMER
	// =========================
	public boolean updateCustomer(Customer customer) throws SQLException {

		String sql = "UPDATE customer " + "SET customername = ?, customeraddress = ? " + "WHERE customerid = ?";

		try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

			stmt.setString(1, customer.getCustomerName());
			stmt.setString(2, customer.getCustomerAddress());
			stmt.setInt(3, customer.getCustomerId());

			int rowsAffected = stmt.executeUpdate();

			if (rowsAffected > 0) {
				logger.info("Customer updated successfully. ID: " + customer.getCustomerId());
			} else {
				logger.warning("No customer found to update. ID: " + customer.getCustomerId());
			}

			return rowsAffected > 0;

		} catch (SQLException e) {

			logger.severe("Error updating customer: " + e.getMessage());

			throw e;
		}
	}

	// =========================
	// DELETE CUSTOMER
	// =========================
	public boolean deleteCustomer(int customerId) throws SQLException {

		String sql = "DELETE FROM customer WHERE customerid = ?";

		try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

			stmt.setInt(1, customerId);

			int rowsAffected = stmt.executeUpdate();

			if (rowsAffected > 0) {
				logger.info("Customer deleted successfully. ID: " + customerId);
			} else {
				logger.warning("No customer found to delete. ID: " + customerId);
			}

			return rowsAffected > 0;

		} catch (SQLException e) {

			logger.severe("Error deleting customer: " + e.getMessage());

			throw e;
		}
	}

	// =========================
	// GET ALL CUSTOMERS
	// =========================
	public List<Customer> getCustomers() throws SQLException {

		List<Customer> customers = new ArrayList<>();

		String sql = "SELECT * FROM customer";

		try (Connection conn = DBConnection.getConnection();
				PreparedStatement stmt = conn.prepareStatement(sql);
				ResultSet rs = stmt.executeQuery()) {

			while (rs.next()) {

				Customer customer = new Customer(rs.getInt("customerid"), rs.getString("customername"),
						rs.getString("customeraddress"));

				customers.add(customer);
			}

			logger.info("Retrieved " + customers.size() + " customer(s) from the database.");

		} catch (SQLException e) {

			logger.severe("Error retrieving all customers: " + e.getMessage());

			throw e;
		}

		return customers;
	}

	// =========================
	// GET CUSTOMER BY ID
	// =========================
	public Customer getCustomerById(int customerId) throws SQLException, CustomerNotFoundException {

		String sql = "SELECT * FROM customer WHERE customerid = ?";

		try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

			stmt.setInt(1, customerId);

			try (ResultSet rs = stmt.executeQuery()) {

				if (rs.next()) {

					Customer customer = new Customer(rs.getInt("customerid"), rs.getString("customername"),
							rs.getString("customeraddress"));

					logger.info("Customer retrieved successfully. ID: " + customerId);

					return customer;
				}

				logger.warning("Customer not found. ID: " + customerId);

				throw new CustomerNotFoundException(customerId);

			} catch (SQLException e) {

				logger.severe("Error getting customer by ID: " + e.getMessage());

				throw e;
			}
		}
	}
}