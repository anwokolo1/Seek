package seek;

public class Music extends CustomFile{
	
	public Music (String file) {
		Super(file);
	}
	
	public void setDescription() {
		if(isDirectory()) {
			addHint("Don't~ stop believing~ O_o" + list().length + " welp... they say seasons don't fear the reaper");
		}
	}
}
