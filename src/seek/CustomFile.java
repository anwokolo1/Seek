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
	
	/** */
	public String getDescription() {
		return description;
	};
	
	/** */
	public void addHint(String... hint) {
		for (String h : hint)
			if (h.length() > 0) hints.add(h);
	}
	
	/** */
	public void removeHint(int idx) {
		hints.remove(idx);
	}
	
	/** */
	public void removeHint(String hint) {
		hints.remove(hint);
	}	
	
	/** */
	public void forwardIndex() {
		if (++index >= hints.size()) index = 0;
	}
	
	/** */
	protected abstract void setDescription();
}