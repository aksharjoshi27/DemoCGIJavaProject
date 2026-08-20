package com.cgi.bean;

public class Customer {
 
	
	private int customerId;
 
	private String customerName;
	private String customerAddress;
	/**
	 * @param customerId
	 * @param customerName
	 * @param customerAddress
	 */
	public Customer(int customerId, String customerName, String customerAddress) {
		super();
		this.customerId = customerId;
		this.customerName = customerName;
		this.customerAddress = customerAddress;
	}
 
 
	/**
	 * @return the customerId
	 */
	public int getCustomerId() {
		return customerId;
	}
 
	/**
	 * @param customerId the customerId to set
	 */
	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}
 
	/**
	 * @return the customerName
	 */
	public String getCustomerName() {
		return customerName;
	}
 
	/**
	 * @param customerName the customerName to set
	 */
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
 
	/**
	 * @return the customerAddress
	 */
	public String getCustomerAddress() {
		return customerAddress;
	}
 
	/**
	 * @param customerAddress the customerAddress to set
	 */
	public void setCustomerAddress(String customerAddress) {
		this.customerAddress = customerAddress;
	}

	@Override
	public String toString() {
		return "Customer [customerId=" + customerId + ", customerName=" + customerName + ", customerAddress="
				+ customerAddress + ", toString()=" + super.toString() + "]";
	}
 
 
}
