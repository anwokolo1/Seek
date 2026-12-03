/*
 * Author: Analeigh Nwokolo
 * Date: 12/1/2026
 * Program: ImageFile
 * Purpose: contains methods if the chosen file is an image
 */

package seek;

public class ImageFile extends CustomFile {
	public ImageFile(String file) throws Exception {
		super(file);
	}
	
	protected void setHintDescription() {
		if (isDirectory()) {
			addHint("Oooo... you really don't wanna lose this one (꒪ȏ꒪;)",
					list().length + "Yikes");
			
		}
		else {
			
		}
	}
}
