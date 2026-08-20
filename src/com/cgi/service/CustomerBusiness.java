/**
* 
*/
package com.cgi.service;
 
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
 
import com.cgi.bean.Customer;
import com.cgi.dao.CustomerDao;
import com.cgi.exception.CustomerNotFoundException;
import com.cgi.exception.InvalidInputException;
 
/**
* @author Dell
*
*/
public class CustomerBusiness {
	// declare the Collection here 
	 private List<Customer> customers =new ArrayList<>();
	 private CustomerDao customerDao = new CustomerDao();

	// create Customer Method 
	    public void addCustomer(Customer customer) throws InvalidInputException {
	       System.out.println(" in Add Customer Method");
	       // add the Data in collection 
	       try {
			customerDao.addCustomer(customer);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	    }

	    // UPDATE
	    public boolean updateCustomer(Customer customer)
	            throws InvalidInputException {

	        if (customer == null) {
	            throw new InvalidInputException("Customer cannot be null.");
	        }

	        try {
	            return customerDao.updateCustomer(customer);

	        } catch (SQLException e) {
	            throw new InvalidInputException(
	                "Unable to update customer: " + e.getMessage()
	            );
	        }
	    }


	    // DELETE
	    public boolean deleteCustomer(int customerId)
	            throws InvalidInputException {

	        try {
	            return customerDao.deleteCustomer(customerId);

	        } catch (SQLException e) {
	            throw new InvalidInputException(
	                "Unable to delete customer: " + e.getMessage()
	            );
	        }
	    }


	    // GET ALL
	    public List<Customer> getCustomers()
	            throws InvalidInputException {

	        try {
	            return customerDao.getCustomers();

	        } catch (SQLException e) {
	            throw new InvalidInputException(
	                "Unable to retrieve customers: " + e.getMessage()
	            );
	        }
	    }


	    // GET BY ID
	    public Customer getCustomerById(int customerId)
	            throws InvalidInputException, CustomerNotFoundException {

	        try {
	            return customerDao.getCustomerById(customerId);

	        } catch (SQLException e) {
	            throw new InvalidInputException(
	                "Unable to retrieve customer: " + e.getMessage()
	            );
	        }
	    }

}