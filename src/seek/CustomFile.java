/*
 * Author: Analeigh Nwokolo
 * Date: 11/30/2026
 * Program: CustomFile
 * Purpose: template for files that are prompted for deletion 
 */


package seek;

public abstract class CustomFile extends java.io.File {
	private String description;
	
	protected CustomFile(String file) {
		super(file);
	}
	
	/** */
	public abstract String getDescription();
	
	/** */
	protected abstract void setDescription();
}
