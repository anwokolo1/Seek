/*
	Class Name: Music
	Programmer Name: Eris Thompson
	Date: 12/7/2026
	Purpose: Creates the expected behavior for Shortcut (.ink) type files
 */

package seek;

public class Shortcut extends CustomFile{
	
	public Shortcut(String file) throws Exception {
		super(file);
	}
	
	/**
	 * Adds specific hints based on Shortcut (.ink) files.
	 */
	public void setHintDescriptions() {
		if(isDirectory()) {
			addHint(". ݁₊ ⊹ . ݁˖ . ݁. ݁₊ ⊹ . ݁˖ . ݁ Your warp gate is under attack . ݁₊ ⊹ . ݁˖ . ݁. ݁₊ ⊹ . ݁˖ . ݁",
					"Ryze would never~",
					"Maybe checkout your inked up files, heard they go hard ",
					"All I'm saying is I personally wouldn't want to lose fast travel",
					"You're enderpearl stash is about to disappear ( -_•)ᡕᠵデᡁ᠊╾━💥",
					"Blink is a mage spell unlocked at level 20 on the WoW forever servers, crucial for kiting and avoiding dangerous packs, many consider blink to be the most quinticential of all mage skills. Additionally Blink is unlocked for all professions on both Classic servers as well as Retail. (⌐⎚_⎚)");
		}
	}
}
