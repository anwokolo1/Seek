//ATTRIBUTE
//path_array: an array of all the paths that the program is allowed to go through
//file_path: the path of the text_file containing the file settings

// METHODS
//add_path method: adds a path to the array and checks if it is valid. If not, it throws an exception.
//remove_path method: removes a path from the array and throws an exception if it does not exist or cannot be removed. Account for all possible exceptions that can be handled through testing.
//get_user_settings method: Create the asking loop in the flowchart using Scanner to get inputs.
//get_current_settings(Account account) method: if the account pathSetting has a path in the file system, del
//create_settings() method: create text file with the settings. Figure out how to organize it. ASk GPT if you need help.


package seek;

public class PathSetting {
	private String[] path_array;
	private String file_path;
	
	public PathSetting() {
}
	public String[] getPath_array() {
		return path_array;
	}
	public String getFile_path() {
		return file_path;
	}
	
	public void setPath_array(String[] path_array) {
		this.path_array = path_array;
	}
	public void setFile_path(String file_path) {
		this.file_path = file_path;
	}
}