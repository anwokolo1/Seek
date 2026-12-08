package seek;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.nio.file.Path;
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

/* 
 	Main testing code:
 	
 	Scanner input = new Scanner(System.in);
		
		System.out.println("Please enter your account name: ");
		String accountName = input.nextLine().trim();
		
		System.out.println("Please enter your password: ");
		String password = input.nextLine().trim();
		
		Account user = new Account(accountName, password, input);
		
		
		user.accountLoginInfo(user.getAccountName(), user.getPassword(), input);
		
*/


public class Account {
	private String accountName;
	private String password;
	private static int id;
	private PathSetting pathSettings;
	
	
	public Account() {
		this.accountName = "Admin";
		this.password = "password123";
		id = -1;
	}
	
	/**
	 * Returns the account name
	 * @return the account name...
	 */
	public String getAccountName() {
		return this.accountName;
	}
	
	/**
	 * guest what... returns the password (who could have guessed?)
	 * @return the users password
	 */
	public String getPassword() {
		return this.password;
	}
	
	/**
	 * returns the id
	 * @return id (dynamically changes for each Account creation)
	 */
	public int getId() {
		return id;
	}
	// Establish pathSettings once it's finished
	public Account(String accountName, String password, Scanner input) {
		accountLoginInfo(accountName, password, input);
	}
	
	 // Establish pathSettings once it's finished
	private void setPathSettings(Scanner input) {
		File file = new File(pathSettings.getAccountPathSettingPath());
		//if the file doesn't exist
		if (!file.exists()) {
			pathSettings.createSetting(pathSettings.getAccountPathSettingPath()); }
		else {pathSettings.saveExistingSettings();}
			//handle input here such as if 1, 2, or 3 call certain pathSetting method
		handlePathSettingInput(input);
		
	}
	
	private void handlePathSettingInput(Scanner input) {
		String userInput;
		boolean inSettings = true;
		System.out.println("Here, you write the paths you want to allow the program to access based off of the root one!");
		System.out.println("If you do not put anything, you will have to use the root one by default.");
		
		do {
			System.out.println("\nHere are your current path settings:");
			pathSettings.display();
			System.out.print("Enter 1 to delete a path setting, 2 to add a new one, and 3 to quit: ");
			try {
				userInput = input.nextLine().trim();
				
				switch(userInput) {
					case "1" -> pathSettings.removePath();
					case "2" -> pathSettings.addPath();
					case "3" -> inSettings = false;
					default -> System.out.println("Invalid input. Please try again.");
				}
			}
			catch (InputMismatchException e) {
				System.out.println("Invalid input, please try again.");
				input.nextLine();
			}
		} while(inSettings);
	}
	
	public ArrayList<String> getAccountFilePaths() {
		return pathSettings.getPathList();
	}
	
	public void removePath(File file) {
		pathSettings.getPathList().remove(file.getAbsolutePath());
		pathSettings.createSetting();
	}
	
	public String getFilePath() {
		return pathSettings.getFilePath();
	}
	
	/**
	 * creates the users account based on given params
	 * @param accountName the finalized account name inserted into the accountLoginInfo file
	 * @param password the finalized password inserted into the accountLoginInfo file
	 */
	private void createAccount(String accountName, String password) {
		this.accountName = accountName;
		this.password = password;
	}
	
	// Claude helped augment my code to this when bug-fixing.
	
	/**
	 * Separate PrintWriter manager that handles adding accounts to the accountLoginInfo file in an isolated manner.
	 * @param file accountLoginInfo primarily though could be used for other files (such as a path settings file)
	 * @param accountName Users account name
	 * @param password Users password
	 */
	private void appendAccount(File file, String accountName, String password) throws Exception {
		if (!file.exists()) {
			System.out.println("No existing accounts file.\nCreating new one...");
			file.createNewFile();
		}
	    try (
			Scanner feed = new Scanner(file);
			PrintWriter writer = new PrintWriter(new FileWriter(file, true));
		) {
			while (feed.hasNextLine()) {
				String currentLine = feed.nextLine();
				int idx = currentLine.indexOf(',');
				String user = currentLine.substring(0, idx);
				String pass = currentLine.substring(idx + 1, currentLine.lastIndexOf(','));
				if (
					accountName.equals(user) &&
					password.equals(pass))
					throw new Exception("Account credentials already exist.");
			}
			System.out.println("Creating new account...");
			lastId(new File("accountLoginInfo.txt"));
			id++;
			writer.println(accountName + "," + password + "," + getId());
			System.out.println("Successfully created new account!");
	    } catch (IOException ioE) {
	        System.out.println("An error has occurred appending the account info: " + ioE.getMessage());
	    }
	}
	
	// Claude helped augment my code to this.

	/**
	 * Loops through the accountLoginInfo file to look for a proper set of accoutName,password
	 * @param file accountLoginInfo (exclusively uses this)
	 * @param accountName The account name that is being searched for
	 * @param password The password that is being searched for
	 * @return a boolean value that returns true if the creds exist and false if they don't
	 */
	private boolean credentialsExist(File file, String accountName, String password) {
	    if (!file.exists()) {
	        return false;
	    }
	    try (Scanner reader = new Scanner(file)) {
	        while (reader.hasNextLine()) {
				String currentLine = reader.nextLine();
				String credentials = currentLine.substring(0, currentLine.lastIndexOf(','));
		        if (credentials.equals(accountName + "," + password)) {
		            setId(currentLine);
		            return true;
		        }
	        }
	    } catch (IOException ioE) {
	        System.out.println(ioE.getMessage());
	    }
	    return false;
	}
	
	private void lastId(File file) {
		
		try (Scanner reader = new Scanner(file)) {
			String lastLine = "0"; //if no previous lines, this one is first account added.
	        while (reader.hasNextLine()) {
	            
	            lastLine = reader.nextLine();
	                
	            }
	        
	        setId(lastLine);
	        
		}
	     catch (IOException ioE) {
	        System.out.println(ioE.getMessage());
	    }
	}

	private void setId(String input) {
		id = Integer.parseInt(input.substring(input.lastIndexOf(',') + 1));
	}
	
	/**
	 * Creates the accountLoginInfo file if it doesn't exist.
	 * If the login info is not found in the accountLoginInfo file then it asks you to either retry inputing it or create a new account using the unknown info.
	 * @param accountName The users inputted account name
	 * @param password The users inputted password
	 * @param input A scanner built in main, transferred over to avoid I/O errors
	 */
	public void accountLoginInfo(String accountName, String password, Scanner input) {
		try {
	
			File loginInfo = new File("accountLoginInfo.txt");
				
			while (!credentialsExist(loginInfo, accountName, password)) {
				
		        System.out.println("Account information could not be found.");
		        System.out.println("Press 1 to retry\nPress 2 to create account with the given login");
		        
		        String choice = input.nextLine().trim();

		        if (choice.equals("2")) {
		        	if (accountName.length() <= 1 || password.length() <= 1) {
		        		System.out.println("Invalid account credentials. Must be at least greater than one character in length.");
		        		continue;
		        	}
		        	
		            appendAccount(loginInfo, accountName, password);
		            
		            break;
		            
		        } else if (choice.equals("1")) {
		        	
		            System.out.println("Account name: ");
		            accountName = input.nextLine().trim();
		            
		            System.out.println("Password: ");
		            password = input.nextLine().trim();
		            
		        } else {
		        	
		            System.out.println("Invalid choice.");
		            
		        }
		    }
		    createAccount(accountName, password);
		    pathSettings = new PathSetting(this);
		    setPathSettings(input);
		} catch(Exception E) {
			System.out.println("An error has occurred: " + E.toString());
			System.exit(0);
		}
	}
}