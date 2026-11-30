package seek;
import java.util.Scanner;

/*
	Program: Account
	Programmer Name: Eris Thompson
	Date: 11/30/2026
	Purpose: Create and manage accounts along with their file settings.
*/

public class Account {
	private String accountName;
	private String password;
	// private PathSetting pathSettings;
	
	
	/* 
		Make a standard constructor with the 'base user' information 
		then put the 'createAccount' constructor in a method
		Method will check for existing account data that matches
		Account creation will happen if there is no such data
	*/
	
	// Establish pathSettings once it's finished
	public Account(String accountName, String password, Scanner input) {
		createAccount(accountName, password);
	}
	
	 // Establish pathSettings once it's finished
	private void createAccount(String accountName, String password) {
		this.accountName = accountName;
		this.password = password;
		
	}
	
	
	
	
}
