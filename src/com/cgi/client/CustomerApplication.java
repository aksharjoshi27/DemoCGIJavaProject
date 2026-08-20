package com.cgi.client;

import java.util.Scanner;
import java.util.logging.Logger;

import com.cgi.bean.Customer;
import com.cgi.exception.CustomerNotFoundException;
import com.cgi.exception.InvalidInputException;
import com.cgi.format.DemoStringFormat;
import com.cgi.service.CustomerBusiness;

public class CustomerApplication {

	private static final Logger logger = Logger.getLogger(CustomerApplication.class.getName());

	public static void main(String[] args) {

		CustomerBusiness customerBusiness = new CustomerBusiness();
		Scanner sc = new Scanner(System.in);

		logger.info("=================================");
		logger.info("Customer Management Application Started");
		logger.info("Application Start Time: " + DemoStringFormat.getCurrentDateTime());
		logger.info("=================================");

		int choice;

		do {

			System.out.println("\n=================================");
			System.out.println("       CUSTOMER MANAGEMENT");
			System.out.println("=================================");
			System.out.println("1. Add Customer");
			System.out.println("2. Update Customer");
			System.out.println("3. Delete Customer");
			System.out.println("4. List All Customers");
			System.out.println("5. Get Customer By ID");
			System.out.println("6. Exit");
			System.out.println("=================================");
			System.out.println("Enter your choice:");

			while (!sc.hasNextInt()) {

				logger.warning("Invalid menu choice entered at " + DemoStringFormat.getCurrentDateTime());

				System.out.println("Invalid choice. Please enter a number.");

				sc.nextLine();
			}

			choice = sc.nextInt();
			sc.nextLine();

			logger.info("User selected menu option: " + choice + " at " + DemoStringFormat.getCurrentDateTime());

			switch (choice) {

			// ==========================================
			// ADD CUSTOMER
			// ==========================================
			case 1:

				int numberOfCustomers;

				while (true) {

					System.out.println("Enter Number of Customers:");

					if (sc.hasNextInt()) {

						numberOfCustomers = sc.nextInt();
						sc.nextLine();

						if (numberOfCustomers > 0) {
							break;
						}

						logger.warning("User entered zero or negative number " + "of customers.");

						System.out.println("Number of customers must be greater than 0.");

					} else {

						logger.warning("Invalid number of customers entered.");

						System.out.println("Invalid input. Please enter a number.");

						sc.nextLine();
					}
				}

				for (int i = 0; i < numberOfCustomers; i++) {

					System.out.println("Enter Customer ID:");
					int id = sc.nextInt();
					sc.nextLine();

					System.out.println("Enter Customer Name:");
					String name = sc.nextLine().trim();

					System.out.println("Enter Customer Address:");
					String address = sc.nextLine().trim();

					Customer customer = new Customer(id, name, address);

					try {

						customerBusiness.addCustomer(customer);

						logger.info("Customer added successfully. " + "ID: " + id + ", Time: "
								+ DemoStringFormat.getCurrentDateTime());

						System.out.println("Customer added successfully.");

					} catch (InvalidInputException e) {

						logger.warning("Invalid customer input for ID " + id + ": " + e.getMessage());

						System.out.println(e.getMessage());
					}
				}

				break;

			// ==========================================
			// UPDATE CUSTOMER
			// ==========================================
			case 2:

				int updateId;

				while (true) {

					System.out.println("Enter Customer ID:");

					if (sc.hasNextInt()) {

						updateId = sc.nextInt();
						sc.nextLine();

						break;

					} else {

						logger.warning("Invalid customer ID entered " + "for update.");

						System.out.println("Invalid ID. Please enter a number.");

						sc.nextLine();
					}
				}

				String updateName;

				while (true) {

					System.out.println("Enter Customer Name:");

					updateName = sc.nextLine().trim();

					if (!updateName.isEmpty()) {
						break;
					}

					logger.warning("Empty customer name entered " + "during update.");

					System.out.println("Customer name cannot be empty.");
				}

				String updateAddress;

				while (true) {

					System.out.println("Enter Customer Address:");

					updateAddress = sc.nextLine().trim();

					if (!updateAddress.isEmpty()) {
						break;
					}

					logger.warning("Empty customer address entered " + "during update.");

					System.out.println("Customer address cannot be empty.");
				}

				try {

					boolean updated = customerBusiness
							.updateCustomer(new Customer(updateId, updateName, updateAddress));

					if (updated) {

						logger.info("Customer updated successfully. " + "ID: " + updateId + ", Time: "
								+ DemoStringFormat.getCurrentDateTime());

						System.out.println("Customer updated successfully.");

					} else {

						logger.warning("Customer not found for update. " + "ID: " + updateId);

						System.out.println("Customer with ID " + updateId + " does not exist.");
					}

				} catch (InvalidInputException e) {

					logger.severe("Error updating customer ID " + updateId + ": " + e.getMessage());

					System.out.println(e.getMessage());
				}

				break;

			// ==========================================
			// DELETE CUSTOMER
			// ==========================================
			case 3:

				int deleteId;

				while (true) {

					System.out.println("Enter Customer ID to delete:");

					if (sc.hasNextInt()) {

						deleteId = sc.nextInt();
						sc.nextLine();

						break;

					} else {

						logger.warning("Invalid customer ID entered " + "for deletion.");

						System.out.println("Invalid ID. Please enter a number.");

						sc.nextLine();
					}
				}

				try {

					boolean deleted = customerBusiness.deleteCustomer(deleteId);

					if (deleted) {

						logger.info("Customer deleted successfully. " + "ID: " + deleteId + ", Time: "
								+ DemoStringFormat.getCurrentDateTime());

						System.out.println("Customer deleted successfully.");

					} else {

						logger.warning("Customer not found for deletion. " + "ID: " + deleteId);

						System.out.println("Customer with ID " + deleteId + " does not exist.");
					}

				} catch (InvalidInputException e) {

					logger.severe("Error deleting customer ID " + deleteId + ": " + e.getMessage());

					System.out.println(e.getMessage());
				}

				break;

			// ==========================================
			// LIST ALL CUSTOMERS
			// ==========================================
			case 4:

				logger.info("User requested all customers at " + DemoStringFormat.getCurrentDateTime());

				System.out.println("<-------All Customers-------->");

				try {

					if (customerBusiness.getCustomers().isEmpty()) {

						logger.warning("No customers found in database.");

						System.out.println("No customers available.");

					} else {

						for (Customer customer : customerBusiness.getCustomers()) {

							System.out.println(customer);
						}

						logger.info("All customers retrieved successfully.");
					}

				} catch (InvalidInputException e) {

					logger.severe("Error retrieving customers: " + e.getMessage());

					System.out.println(e.getMessage());
				}

				break;

			// ==========================================
			// GET CUSTOMER BY ID
			// ==========================================
			case 5:

				int searchId;

				while (true) {

					System.out.println("Enter Customer ID to search:");

					if (sc.hasNextInt()) {

						searchId = sc.nextInt();
						sc.nextLine();

						break;

					} else {

						logger.warning("Invalid customer ID entered " + "for search.");

						System.out.println("Invalid ID. Please enter a number.");

						sc.nextLine();
					}
				}

				try {

					Customer customer = customerBusiness.getCustomerById(searchId);

					logger.info("Customer found. ID: " + searchId + ", Time: " + DemoStringFormat.getCurrentDateTime());

					System.out.println("Customer found:");
					System.out.println(customer);

				} catch (CustomerNotFoundException e) {

					logger.warning("Customer not found. ID: " + searchId);

					System.out.println(e.getMessage());

				} catch (InvalidInputException e) {

					logger.severe("Error retrieving customer ID " + searchId + ": " + e.getMessage());

					System.out.println(e.getMessage());
				}

				break;

			// ==========================================
			// EXIT
			// ==========================================
			case 6:

				logger.info("Customer Management System exiting at " + DemoStringFormat.getCurrentDateTime());

				System.out.println("Exiting Customer Management System...");

				break;

			// ==========================================
			// INVALID CHOICE
			// ==========================================
			default:

				logger.warning("Invalid menu choice selected: " + choice);

				System.out.println("Invalid choice. Please select between 1 and 6.");
			}

		} while (choice != 6);

		sc.close();

		logger.info("Customer Management System terminated at " + DemoStringFormat.getCurrentDateTime());

		System.out.println("Program terminated.");
	}
}