/*
 * Author: Analeigh Nwokolo
 * Date: 12/7/2026
 * Program: FolderFile
 * Purpose: special hints for folders
 */

package seek;

public class FolderFile extends CustomFile {
	public FolderFile(String file) throws Exception {
		super(file);
	}
	
	public void setHintDescriptions() {
		addHint("...",
				"HA\nYou're screwed. There is no joke here.",
				list().length + ". Read it, and determine whether you make haste or give up...",
				" （´・｀ ）♡ Yeahhhh, savor it and all around it well",
				"I know many people that have a rock, penny, anime (weebs), and more collecting hobby."
				+ "\nI guess I relate! I like collecting memories and burning them forever (☞^o^)☞",
				"Would you rather prefer losing a pound of bricks or a pound of feathers?");
	}
}
