/*
 * Author: Analeigh Nwokolo
 * Date: 11/30/2026
 * Program: CustomFile
 * Purpose: template for files that are prompted for deletion 
 */


package seek;

import java.util.ArrayList;

public abstract class CustomFile extends java.io.File {
	/**
	 * variable a part of File class
	 */
	private static final long serialVersionUID = 1L;
	protected String description;
	private ArrayList<String> hints = new ArrayList<>();
	private int index;
	
	protected CustomFile(String file) {
		super(file);
	}
	
	/** 
	 * returns the description of the current hint
	*/
	public String getDescription() {
		return description;
	};
	
	/**
	 *  Takes n arguments of hints and adds them to a hints arraylist
	*/
	public void addHint(String... hint) {
		for (String h : hint)
			if (h.length() > 0) hints.add(h);
	}
	
	/**
	 * Removes a hint at a specific index
	*/
	public void removeHint(int idx) {
		hints.remove(idx);
	}
	
	/**
	 * Removes a hint with a specific string
	*/
	public void removeHint(String hint) {
		hints.remove(hint);
	}	
	
	/**
	 * 
	 */
	public void forwardIndex() {
		if (++index >= hints.size()) index = 0;
	}
	
	/**
	*/
	protected abstract void setDescription();
}