/**
* 
*/
package com.cgi.input;
 
import java.util.Scanner;
 
/**
* @author Dell
*
*/
public class InputScanner {
 
	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// this sample code will elebrate the input output form the console 
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your name -->");
		String name=sc.nextLine();
		System.out.println("Enter your Age-->");
		int age=sc.nextInt();
		System.out.println("Entry your salary-->");
		double salary = sc.nextDouble();
		System.out.println(" \n--- Customers Details-->");
		System.out.println("Name : " +name);
		System.out.println("Age :" +age);
		System.out.println("salary :" +salary);
		sc.close();
	}
 
}