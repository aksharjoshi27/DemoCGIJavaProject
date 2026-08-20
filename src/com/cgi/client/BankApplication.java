/**
 * 
 */
package com.cgi.client;

import com.cgi.exception.inSufficientFundException;
import com.cgi.service.BankService;

/**
 * 
 */
public class BankApplication {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BankService bankService = new BankService();
		System.out.println("Depositing 1000");
		bankService.deposit(1000);
		
		try {
			System.out.println("Withdrawing 500");
			bankService.withdraw(500);
			System.out.println("Withdrawing 300");
			bankService.withdraw(300);
		} catch (inSufficientFundException e) {
			System.out.println("Amount is insufficient " + e.getAmount());
		}
	}

}
