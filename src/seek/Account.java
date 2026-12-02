package seek;
import java.util.Scanner;
import java.io.File;
import java.io.PrintWriter;
import java.io.IOException;
import java.io.FileWriter;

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
	
	public String getAccountName() {
		return this.accountName;
	}
	
	public String getPassword() {
		return this.password;
	}
	// Establish pathSettings once it's finished
	public Account(String accountName, String password, Scanner input) {
		createAccount(accountName, password);
	}
	
	 // Establish pathSettings once it's finished
	private void createAccount(String accountName, String password) {
		this.accountName = accountName;
		this.password = password;
		
	}
	
	// Claude helped augment my code to this.
	private void appendAccount(File file, String accountName, String password) {
	    try (PrintWriter writer = new PrintWriter(new FileWriter(file, true))) {
	        writer.println(accountName + "," + password);
	    } catch (IOException ioE) {
	        System.out.println(ioE.getMessage());
	    }
	}
	
	// Claude helped augment my code to this.
	// Have everything loop through and implement ALL data from the accountLoginInfo file, not just the first line.
	private boolean credentialsExist(File file, String accountName, String password) {
	    if (!file.exists()) {
	        return false;
	    }
	    try (Scanner reader = new Scanner(file)) {
	        while (reader.hasNextLine()) {
	            if (reader.nextLine().equals(accountName + "," + password)) {
	                return true;
	            }
	        }
	    } catch (IOException ioE) {
	        System.out.println(ioE.getMessage());
	    }
	    return false;
	}
	
	
	public void accountLoginInfo(String accountName, String password, Scanner input) {
		try {
	
			File loginInfo = new File("accountLoginInfo.txt");
				
			if (!credentialsExist(loginInfo, accountName, password)) {
					
					do {
						
						System.out.println("Account information could not be found.");
						System.out.println("Please input your account details: ");
						
						accountName = input.next();
						password = input.next();
						
						System.out.println("We could not find your account information \nPress 1 to retry\nPress 2 to create account with the given login");
						
					} while (!input.nextLine().equals("2"));
					
			appendAccount(loginInfo, accountName, password);
			
			}
			
		} catch(Exception E) {
			System.out.println(E.getMessage());
		}
	}
}
