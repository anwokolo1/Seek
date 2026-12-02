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

/*
 * for (String file : pathSet) {
 * 	System.out.println(file);
 * }
 */
package seek;

import java.util.Scanner;
import java.util.HashSet;
import java.util.ArrayList;
import java.io.IOException;
import java.io.File;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.nio.file.Paths;

//THE PATH ARRAY IS NOW A HASH SET. PUT THE HASH SET IN AN ARRAYLIST

public class PathSetting {
	private HashSet<String> pathSet;
	private String filePath;
	
	public PathSetting() {
		//Path to the user
		String userHome = System.getProperty("user.home"); //Asked Claude for how to dynamically determine the user's file path, just this line
		setFilePath(userHome);
		pathSet.add(filePath);	//Should be concatenated with the other array elements for a full file path
	}
	public HashSet<String> getpathSet() {
		return pathSet;
	}
	public String getFilePath() {
		return filePath;
	}
	
	public void setpathSet(HashSet<String> pathSet) {
		this.pathSet = pathSet;
	}
	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}
	
	public void addPath(HashSet<String> pathSet) {
		Scanner input = new Scanner(System.in);
		
		System.out.println("Your root path is: " + pathSet);
		System.out.println("These are your current file paths:");
		
		for (String file : pathSet) {
			System.out.println(file);
		}
		
		System.out.print("Type the file paths you want to add, excluding the root path. Or type 0 to quit: ");
		String newPath;
		
		do {
			newPath = input.next();
			
			if (newPath == "0") {
				break;
			} else {
				int len = pathSet.size();
				try {	//Asked Claude how to check if a file path inputed exists
					Path path = Paths.get(newPath);
					
					if (Files.exists(path) && Files.isWritable(path)) {
						pathSet.add(newPath);
						System.out.println("Successfuly added path");
					} else {
						System.out.println("Path does not exist, or is not writeable");
					}
				} catch (InvalidPathException ex) {
					System.out.println("Path is not valid " + ex.getMessage());
				}
			}
		} while (newPath != "0");
	}
	public void removePath(HashSet<String> pathSet) {
		Scanner input = new Scanner(System.in);
		
		System.out.println("Your root path is: " + pathSet[0]);
		System.out.println("These are your current file paths:");
		
		for (int i = 1; i < pathSet.size(); i++) {
			System.out.println(i + ": " + pathSet[i]);
		}
		for (String file : pathSet) {
			System.out.println(file);
		}
		
		System.out.print("Type the index of the file paths you want to delete, excluding the root path. Or type 0 to quit: ");
		int pathDel;
		
		do {
			pathDel = Integer.parseInt(input.next());
			
			if (pathDel == 0) {
				break;
			} else {
				try {
					
				} catch (InvalidPathException ex) {
					System.out.println("Path is not valid " + ex.getMessage());
				}
			}
		} while (pathDel != 0);
	}
	//public void getUserSetting() {}
	//public void getCurrentSetting(Account account) {}
	public void createSetting(String filePath) {
		try {
			File pathFile = new File("pathSetting.txt");
			if (pathFile.exists()) {
				PrintWriter writer = new PrintWriter("pathSetting.txt");
				writer.print(pathSet);
			}
		} catch (IOException ex) {
			System.out.println("Cannot create file " + ex.getMessage());
		}
	}
}