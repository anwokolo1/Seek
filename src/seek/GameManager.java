/*
 * Author: Analeigh Nwokolo
 * Date: 12/1/2026
 * Program: GameManager
 * Purpose: drives the game loop
 */

package seek;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.stream.Stream; //learned about this from happycoders.eu

public class GameManager {
	private File victim;
	private Account player;
	
	public GameManager(Account player) {
		this.player = player;
	}
	
	
	public void start() {
		
	}
	
	public void setVictim() {
		//get player path settings
		//get a list of all files in player path settings
		/*
		get the Paths that are acceptable from player path settings
		most likely, these paths should be directories for simplicity + ease of code
		PathSetting would probably have to check if the file already exists in the array, and if not
		then don't add it. Another way is to make the *array* of acceptable elements a set ask him to turn it into a set
		makes my life easier
		*/
		/*
		for (File f : player.pathSettings.getPathSet() {
			try (Stream<Path> stream = Files.walk(player.pathSettings.toPath())) {
				try {
					stream.forEach(System.out::println); //learned with happycoders.eu
				} catch(Exception e) {
					System.out.println(e.toString());
				}
				
			}
		}
		*/
	}
	
	private String getVictim() {
		return victim.getAbsolutePath();
	}

	private void gameLoop() {
		
	}
}