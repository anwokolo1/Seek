/*
 * Author: Analeigh Nwokolo
 * Date: 12/1/2026
 * Program: GameManager
 * Purpose: drives the game loop
 */

package seek;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.FileVisitResult;
import java.util.ArrayList;
import java.util.stream.Stream; //learned about this from happycoders.eu

public class GameManager {
	private java.util.Scanner input;
	private File victim;
	private Account player;
	private int lives;
	private boolean playing;
	
	public GameManager(Account player) {
		this.player = player;
		this.input = new java.util.Scanner(System.in);
	}
	
	public GameManager(Account player, java.util.Scanner input) {
		this.player = player;
		this.input = input;
	}
	
	
	public void start() {
		setVictim();
		lives = 6;
		playing = true;
		System.out.println(getVictim());
		/*
		do {
			try {
				gameLoop();
			}
			catch(java.util.InputMismatchException e) {
				System.out.println("You've entered an invalid input. Please try again.");
				input.nextLine();
			}
		} while(playing);
		
		setPlayerStats();
		*/
		System.out.println("the game ended.");
		//System.out.println(getPlayerStats());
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
		ArrayList<String> pathsToView = player.getAccountFilePaths();	
		
		if (pathsToView.size() <= 1) {
			setRandomVictim(pathsToView.get(0));
			return;
		}
		
		int victimDirIdx = (int) (Math.random() * (pathsToView.size() - 2)) + 1;
		
		setRandomVictim(pathsToView.get(victimDirIdx));
		
		String victimName = victim.getName();
		String victimAbsPath = victim.getAbsolutePath();
		switch(victimName.substring(victimName.lastIndexOf('.'))) {
		case ".txt":
			break;
		
		}
		
	}
	
	private void setRandomVictim(String pathToView) {
		try {
			//learned how to make anonymous class and walkFileTree (specifically SimpleFileVisitor) with ChatGPT, but I wrote everything
			Files.walkFileTree(Path.of(pathToView), new SimpleFileVisitor<Path>() {
				@Override
				public FileVisitResult visitFileFailed(Path file, IOException exc) {
					System.out.println(file + " doesn't have permission");
					
					return FileVisitResult.CONTINUE;
				}
				
				@Override
				public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) {
					if (Math.random() < 0.08) {
						victim = new File(file.toAbsolutePath().toString());
						return FileVisitResult.TERMINATE;
					}
					victim = new File(file.toAbsolutePath().toString());
					return FileVisitResult.CONTINUE;
				}
				
			});
		} catch (Exception e) {
			System.out.println("An error has occurred while searching for victim: " + e.toString());
		}
	}
	
	private String getVictim() {
		return victim.getAbsolutePath();
	}
 
	private void gameLoop() {
		String guess = input.next();
		//logic for if  statement to see if the path location matches the victim location
		//most likely I will be using absolute path to see if it works or not.
		//if the user guessed correctly they win, their stats are printed, and the program asks if they would
		//like to play again.
		//Otherwise the user loses a life.
		//playing is false when the lives is less than or equal to 0 or when the player gets correct guess.
		//Before the file is deleted, record its stats with the setPlayerStats method.
	}
	
	/*
	private String getPlayerStats() {
		
	}
	*/
	private void setPlayerStats() {
		
	}
}