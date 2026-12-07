/*
 * Daniel Smith
 * 12/7/26
 * Docs subclass
 * Gives hints if the file is a document
 */
package seek;

public class Docs extends CustomFile{
	private static final long serialVersionUID = 1L;
	public Docs (String file) throws Exception {
		super(file);
	}

	@Override
	protected void setHintDescriptions() {
		addHint ("This sign can't stop me, cuz I can't read!",
				"It looks like your future depends on this file, would be a shame if it got deleted.",
				"You definitely took took English at least once in school.", "I wouldn't go and try to be an author if I were you.",
				"Why does it say 'Industrial Society and Its Future'? Do I need to report you?", "¡ kΠ∅w ¥⁰'re G∆¥");
	}
}