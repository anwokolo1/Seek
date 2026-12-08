/*
 * Daniel Smith
 * 12/7/26
 * Vids subclass
 * Gives hints if the file is a video
 */
package seek;

public class Vids extends CustomFile {
	private static final long serialVersionUID = 1L;
	public Vids (String file) throws Exception {
		super(file);
	}
	
	@Override
	protected void setHintDescriptions() {
		addHint("Wow, it's like there is 24 pictures every second!", "This looks like a cherished memory, I hope nothing bad happens to it",
				"Ew! Do you show this to your kids man?", "Ew! is that your kids man?", "I think I saw this on YouTube",
				"I'm already out of popcorn!");
	}
}