/*
 * Author: Analeigh Nwokolo
 * Date: 12/1/2026
 * Program: ImageFile
 * Purpose: contains methods if the chosen file is an image
 */

package seek;

public class ImageFile extends CustomFile {
	private static final long serialVersionUID = 1L;
	public ImageFile(String file) throws Exception {
		super(file);
	}
	
	public void setHintDescriptions() {
		addHint("Oooo... you really don't wanna lose this one (꒪ȏ꒪;)",
				length() + "... yikes",
				"I hope you're not sentimental, especially after this spring cleaning ʚ(*´꒳`*)ɞ",
				"You usually want to back these up... HAHAHAHAAHAHAH ( ᗒᗨᗕ )",
				"I doubt this file will enter your recycle bin! xDDDD",
				"1,000 words. That's what will disappear if you can't find me (꒪⌓꒪)"
				);
	}
}
