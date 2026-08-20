/**
* 
*/
package com.cgi.service;
 
import com.cgi.exception.inSufficientFundException;
 
/**
* @author Dell
*
*/
public class BankService {
	// implment the withdrawal & deposit method in code 
	 // fileds here 
	private double balance;
	
	public BankService() {
		super();
	}
 
	// deposit amount oin ATM 
	 public void deposit(double amount) {
		 balance+=amount;
	 }
   // withdrawl mehtod
	 public void withdraw(double amount) throws inSufficientFundException {

		if(amount<=balance) {
              balance-=amount;			
		}else {
			double needs=amount-balance;
			throw new inSufficientFundException(needs);
		}
	 }
}