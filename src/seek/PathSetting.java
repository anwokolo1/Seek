/*
 * Daniel Smith
 * 11/30/26
 * Path Setting
 * Gets and save sthe users settings on which files they allow to be messed with
 */
/*
 *ATTRIBUTE
 * pathSet: an array of all the paths that the program is allowed to go through
 * filePath: the path of the text_file containing the file settings
 * 
 *METHODS
 * addPath method: adds a path to the array and checks if it is valid. If not, it throws an exception.
 * removePath method: removes a path from the array and throws an exception if it does not exist or cannot be removed. Account for all possible exceptions that can be handled through testing.
 * getUserSetting method: Create the asking loop in the flowchart using Scanner to get inputs.
 * getCurrentSetting(Account account) method: if the account pathSetting has a path in the file system, del
 * createSetting() method: create text file with the settings. Figure out how to organize it. ASk GPT if you need help.
 * 
 *HOW TO COMMIT
 * git add .
 * git commit -m "Comment"
 * git push -u origin path_setting
*/

package seek;

import java.util.Scanner;
import java.util.LinkedHashSet;
import java.util.ArrayList;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;


public class PathSetting {
	private String filePath;
	private ArrayList<String> pathList = new ArrayList<String>();
	private Account account;
	private String accountPathSettingPath;
	
	//Constructorer
	public PathSetting(Account account) {
		//Path to the user
		this.account = account;
		accountPathSettingPath = "path_setting" + account.getId() + ".txt";
		String userHome = System.getProperty("user.home"); //Asked Claude for how to dynamically determine the user's file path, just this line
		setFilePath(userHome);
		pathList.add(userHome);
	}
	
	//Getterers

	public String getAccountPathSettingPath() {
		return accountPathSettingPath;
	}

	public String getFilePath() {
		return filePath;
	}
	public ArrayList<String> getPathList() {
		return pathList;
	}
	
	private void removeDuplicates() {
		pathList = new ArrayList<String>(new LinkedHashSet<String>(pathList));
	}
	//Setterers
	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}
	public void setPathList(ArrayList<String> pathList) {
		this.pathList = pathList;
	}
	
	public void display() {
		for (int i = 0; i < pathList.size(); i++)
			System.out.println(pathList.get(i));
		System.out.println();
	}
	
	public void saveExistingSettings() {
		File account = new File(accountPathSettingPath);
		if (!account.exists()) {
			System.out.println("Settings file doesn't exist.");
			return;
		}
		try (Scanner feed = new Scanner(account)) {
			while (feed.hasNextLine()) {
				pathList.add(feed.nextLine());
			}
			removeDuplicates();
		}
		catch(Exception e) {
			System.out.println("An error occurred reading the file: " + e.getMessage());
			System.exit(0);
		}
		
	}
	
	//Allows user to add a new path
	public void addPath() {
		Scanner input = new Scanner(System.in);
		
		System.out.println("Your root path is: " + filePath);
		System.out.println("These are your current file paths:");
		
		/*for (String file : pathSet) {
			System.out.println(file);
		}*/
		for (int i = 1; i < pathList.size(); i++) {
			System.out.println(i + ": " + pathList.get(i));
		}
		System.out.println();
		
		String newPath;
		
		do {
			System.out.print("Type the file paths you want to add, excluding the root path. Or type 0 to quit: ");
			newPath = input.next();
			
			if (newPath.equals("0")) {
				break;
			} else {
				try {	//Asked Claude how to check if a file path inputed exists
					Path path = Paths.get(newPath);
					
					if (new File(path.toAbsolutePath().toString()).isDirectory() && Files.exists(path) && Files.isWritable(path)) {
						if (pathList.contains(newPath)) {
							System.out.println("File path already exists. Please try again.");
						}
						else {
							pathList.add(newPath);
							System.out.println("Successfuly added path");
							saveSetting(Path.of(accountPathSettingPath).toAbsolutePath(), newPath);
						}
					} else {
						throw new InvalidPathException("path does not exist, or is not writeable.", newPath);
					}
				} catch (InvalidPathException ex) {
					System.out.println("Path is not valid: " + ex.getMessage());
					System.out.println("Please try again.");
					input.nextLine();
				}
			}
		} while (newPath != "0");
	}
	
	//Allows user to remove a path. Senior Claude rearranged it so that it works
		public void removePath() {
		    Scanner input = new Scanner(System.in);

		    while (true) {
		        if (pathList.size() <= 1) {
		            System.out.println("There are no paths to remove.");
		            return;
		        }

		        System.out.println("Your root path is: " + pathList.get(0));
		        System.out.println("These are your current file paths:");
		        for (int i = 1; i < pathList.size(); i++) {
		            System.out.println(i + ": " + pathList.get(i));
		        }

		        System.out.print("Type the index of the path to delete, or 0 to quit: ");
		        int pathDel;
		        
		        try {
		            pathDel = Integer.parseInt(input.next());
		        } catch (NumberFormatException ex) {
		            System.out.println("Please enter a number.");
		            continue;
		        }

		        if (pathDel == 0) {
		            return;
		        }

		        if (pathDel == 0 || pathDel >= pathList.size()) {
		            System.out.println("Index must be between 1 and " + (pathList.size() - 1) + ".");
		            continue;
		        }

		        String removed = pathList.remove(pathDel);
		        System.out.println("Removed: " + removed);

		        try {
		            Files.write(Path.of(accountPathSettingPath), pathList);
		        } catch (IOException ex) {
		            System.out.println("Could not save settings: " + ex.getMessage());
		        }
		    }
		}
	//public void getUserSetting() {}
	//public void getCurrentSetting(Account account) {}
	
	//Creates pathSetting file
	public void createSetting(String path) {
		//Asked senior Claude for alllat
		try (PrintWriter writer = new PrintWriter(path)) {
				for (String f : pathList) {
					writer.println(f);
				}
				System.out.println("Sir, it's been dealt with");
				System.out.println(Path.of(path).toAbsolutePath());
		} catch (IOException ex) {
			System.out.println("Cannot create file " + ex.getMessage());
		}
	}
	
	public void createSetting() {
		//Asked senior Claude for alllat
		try (PrintWriter writer = new PrintWriter(accountPathSettingPath)) {
				for (String f : pathList) {
					writer.println(f);
				}
				System.out.println("Sir, it's been dealt with");
				System.out.println(Path.of(accountPathSettingPath).toAbsolutePath());
		} catch (IOException ex) {
			System.out.println("Cannot create file " + ex.getMessage());
		}
	}
	
	public void saveSetting(Path path, String filePath) {
		try {	//Asked Claude how to append a text file
			Files.writeString(path, filePath + "\n", StandardOpenOption.APPEND);
		} catch (IOException ex) {
			System.out.println("Couldn't write to file: " + ex.getMessage());
		}
	}
}