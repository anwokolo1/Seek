package seek;
import java.util.Scanner;
import java.io.File;
import java.io.PrintWriter;
import java.io.IOException;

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
	
	
	public Account() {
		this.accountName = "Admin";
		this.password = "password123";
	}
	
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
	
	
	public void accountLoginInfo(String accountName, String password, Scanner fileRead, Scanner input) {
		try {
			
			File loginInfo = new File("accountLoginInfo");
			
			if (loginInfo.exists()) {
				
				PrintWriter loginInfoWriter = new PrintWriter(loginInfo);
				
				if (!fileRead.nextLine().equals(accountName + "," + password)) {
					
					System.out.println("We could not find your account information \nPress 1 to retry\nPress 2 to create account with the given login");
					if(input.next().equals("1")) {
						// Make this thing a Do While to fix the "Press 1 to retry" (that or suck it up and make this a method then use recursion)
					}
					loginInfoWriter.write(accountName + "," + password);
				} 
				
			}	
			
		} catch(IOException E) {
			
		}
	}
	
	
	
	
	
	
	
	
	
}
