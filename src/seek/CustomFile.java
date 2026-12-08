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
	protected String currentHint;
	private ArrayList<String> hints = new ArrayList<>();
	private int index;
	
	
	protected CustomFile(String file) throws Exception {
		super(file);
		setHintDescriptions();
		if (hints.size() < 6) throw new Exception("You need to create at least 6 hints");
		index = (int) (Math.random() * hints.size());
	}
	
	/** 
	 * returns the description of the current hint
	*/
	public String getCurrentHintDescription() {
		currentHint = hints.get(index);
		forwardIndex();
		return currentHint;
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
	 * forwards the index of the hints
	 */
	public void forwardIndex() {
		if (++index >= hints.size()) index = 0;
	}
	
	/**
	 * set all hint descriptions related to the file here
	 * using the addHint method
	*/
	protected abstract void setHintDescriptions();
}