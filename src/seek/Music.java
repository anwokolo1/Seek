/*
	Class Name: Music
	Programmer Name: Eris Thompson
	Date: 12/7/2026
	Purpose: Creates the expected behavior for music type files
 */

package seek;

public class Music extends CustomFile{
	
	public Music(String file) throws Exception{
		
			super(file);	
			
	}
	
	/**
	 * Adds specific hints based on various Music files.
	 */
	public void setHintDescriptions() {
		if(isDirectory()) {
			addHint("Don't~ stop believing~ O_o",
					"welp... they say seasons don't fear the reaper... hopefully your files don't either",
					"Prepare an electric funeral for your files!!!",
					"One of us is the killer of your files... ",
					"Your files need wings more than Marie does (\"-_-)",
					"Your file is where dragons dwell ദ്ദി ˉ͈̀꒳ˉ͈́ )✧");
		}
	}
}
