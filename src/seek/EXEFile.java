/*
 * Author: Analeigh Nwokolo
 * Date: 12/7/2026
 * Program: EXEFile
 * Purpose: special hints for execution related files
 */

package seek;

public class EXEFile extends CustomFile {
	public EXEFile(String file) throws Exception {
		super(file);
	}
	
	public void setHintDescriptions() {
		addHint(
				"These can be viruses!! You should be more careful with what you download (๑•́ ₃ •̀๑)",
				"The link between GTA6 and Google Chrome (I'm not even kidding)",
				"There are two answers, and one of them will kiss me goodbye (♡´౪`♡)",
				"The least/most obvious hint: sonic",
				"This is my only valentine, but if it were to leave me... D:",
				"Don't you find friend eggs cute... maybe you would if you could guess this already :3"
				);
	}
}
