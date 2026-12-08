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
 * getCurrentSetting(Account account) method: if the account pathSetting has a path in the file system, make that the filePath for
 * createSetting() method: create text file with the settings. Figure out how to organize it. ASk GPT if you need help.
 * 
 *HOW TO COMMIT
 * git add .
 * git commit -m "Comment"
 * git push -u origin path_setting
*/

package seek;

import java.util.Scanner;
import java.util.HashSet;
import java.util.ArrayList;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;


public class PathSetting {
	private HashSet<String> pathSet = new HashSet<String>();
	private String filePath;
	private ArrayList<String> pathList = new ArrayList<String>();
	
	//Constructorer
	public PathSetting() {
		//Path to the user
		String userHome = System.getProperty("user.home"); //Asked Claude for how to dynamically determine the user's file path, just this line
		setFilePath(userHome);
		pathSet.add(filePath);	//Just refrence of the root file. All paths are absolute.
		pathList.addAll(pathSet);
	}
	
	//Getterers
	public HashSet<String> getpathSet() {
		return pathSet;
	}
	public String getFilePath() {
		return filePath;
	}
	public ArrayList<String> getPathList() {
		return pathList;
	}
	
	//Setterers
	public void setpathSet(HashSet<String> pathSet) {
		this.pathSet = pathSet;
	}
	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}
	public void setPathList(ArrayList<String> pathList) {
		this.pathList = pathList;
	}
	
	//Allows user to add a new path
	public void addPath() {
		Scanner input = new Scanner(System.in);
		
		System.out.println("Your root path is: " + pathList.get(0));
		System.out.println("These are your current file paths:");
		
		/*for (String file : pathSet) {
			System.out.println(file);
		}*/
		for (int i = 1; i < pathSet.size(); i++) {
			System.out.println(i + ": " + pathList.get(i));
		}
		
		System.out.print("Type the file paths you want to add, excluding the root path. Or type 0 to quit: ");
		String newPath;
		
		do {
			newPath = input.next();
			
			if (newPath.equals("0")) {
				break;
			} else {
				try {	//Asked Claude how to check if a file path inputed exists
					Path path = Paths.get(newPath);
					
					if (Files.exists(path) && Files.isWritable(path)) {
						pathSet.add(newPath);
						pathList.add(newPath);
						System.out.println("Successfuly added path");
						saveSetting(Path.of("pathSetting.txt").toAbsolutePath(), newPath);
					} else {
						System.out.println("Path does not exist, or is not writeable");
					}
				} catch (InvalidPathException ex) {
					System.out.println("Path is not valid " + ex.getMessage());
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
		            pathDel = Integer.parseInt(input.nextLine().trim());
		        } catch (NumberFormatException ex) {
		            System.out.println("Please enter a number.");
		            continue;
		        }

		        if (pathDel == 0) {
		            return;
		        }

		        if (pathDel < 1 || pathDel >= pathList.size()) {
		            System.out.println("Index must be between 1 and " + (pathList.size() - 1) + ".");
		            continue;
		        }

		        String removed = pathList.remove(pathDel);
		        System.out.println("Removed: " + removed);

		        try {
		            Files.write(Path.of("pathSetting.txt"), pathList);
		        } catch (IOException ex) {
		            System.out.println("Could not save settings: " + ex.getMessage());
		        }
		    }
		}
	//public void getUserSetting() {}
	//public void getCurrentSetting(Account account) {}
	
	//Creates pathSetting file
	public void createSetting() {
		//Asked senior Claude for alllat
		try (PrintWriter writer = new PrintWriter("pathSetting.txt")) {
				writer.println(pathSet);
				System.out.println("Sir, it's been dealt with");
				System.out.println(Path.of("pathSetting.txt").toAbsolutePath());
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