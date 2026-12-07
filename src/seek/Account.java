package seek;
import java.util.Scanner;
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
	private PathSetting pathSettings = new PathSetting();
	
	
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
		createAccount(accountName, password);
		setPathSettings();
	}
	
	 // Establish pathSettings once it's finished
	private void setPathSettings() {
		File file = new File("pathSettings.txt");
		//if the file doesn't exist
		if (!file.exists()) {
			pathSettings.createSetting("pathSettings.txt");
			//handle input here such as if 1, 2, or 3 call certain pathSetting method
			
		}
		//create else if for if the file exists but user path setting does not.
		//same here. would have to handle input if 1, 2, or 3 call certain pathSetting method
		else {
			// make it so the user path settings is taken appropriately
			//if a file does exist and this user's path setting's also exists
		}
		
	}
	
	private void handlePathSettingInput(Scanner input) {
		pathSettings.display();
		System.out.print("Type 1 to modify the current path settings and type 2 to quit: ");
		int userInput = input.nextInt();
		if (userInput == 1) {
			
		}
	}
	
	public ArrayList<String> getAccountFilePaths() {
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
			id++;
			writer.println(accountName + "," + password + "," + getId());
	    } catch (IOException ioE) {
	        System.out.println(ioE.getMessage());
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
	            if (currentLine.equals(accountName + "," + password)) {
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

		    this.accountName = accountName;
		    this.password = password;
			
		} catch(Exception E) {
			System.out.println(E.getMessage());
		}
	}
}