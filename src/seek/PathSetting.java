/*
 *ATTRIBUTE
 * pathArray: an array of all the paths that the program is allowed to go through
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
import java.io.IOException;
import java.io.File;
import java.io.PrintWriter;
//import java.nio.file.Path;
//import java.nio.file.Paths;

public class PathSetting {
	private String[] pathArray;
	private String filePath;
	
	public PathSetting() {
		//Path to the user. Asked Claude for how to dynamically determine the user's file path
		String userHome = System.getProperty("user.home");
		setFilePath(userHome);
		pathArray[0] = filePath; //Should be concatenated with the other array elements for a full file path
	}
	public String[] getPathArray() {
		return pathArray;
	}
	public String getFilePath() {
		return filePath;
	}
	
	public void setPathArray(String[] pathArray) {
		this.pathArray = pathArray;
	}
	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}
	
	public void addPath(String[] pathArray) {
		
	}
	public void removePath(String[] pathArray) {
		
	}
	//public void getUserSetting() {}
	//public void getCurrentSetting(Account account) {}
	public void createSetting(String filePath) {
		try {
			File pathFile = new File("pathSetting.txt");
			if (pathFile.exists()) {
				PrintWriter writer = new PrintWriter("pathSetting.txt");
				writer.print(pathArray);
			}
		} catch (IOException ex) {
			System.out.println("Uh oh");
		}
	}
}