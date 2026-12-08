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

public class GameManager {
	private static final int TOTAL_LIVES = 6;
	private java.util.Scanner input;
	private File victim;
	private CustomFile specializedVictim;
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
	
	
	/**
	 * starts a new game
	 */
	public void start() {
		victim = null;
		specializedVictim = null;
		setVictim();
		lives = TOTAL_LIVES;
		playing = true;
		System.out.println(getVictim());
		File root = new File(player.getFilePath());
		long startingSpace = root.getFreeSpace();
		do {
			try {
				gameLoop();
			}
			catch(java.util.InputMismatchException e) {
				System.out.println("You've entered an invalid input. Please try again.");
				input.nextLine();
			}
			catch(Exception e) {
				System.out.println("An error has occurred: " + e.getMessage());
				System.exit(0);
			}
		} while(playing);
		
		System.out.println("Free space before: " + startingSpace);
		System.out.println("Free space after: " + root.getFreeSpace());
		//System.out.println(getPlayerStats());
	}
	
	/**
	 * sets a file or directory to be deleted if the player doesn't win
	 */
	private void setVictim() {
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
		
		
		if (pathsToView.size() <= 0) {
			System.out.println("You have no files to play with.");
			System.exit(0);
		}
		
		if (pathsToView.size() == 1) {
			setRandomVictim(pathsToView.get(0));
		}
		else {
			int victimDirIdx = (int) (Math.random() * (pathsToView.size() - 1)) + 1;
			setRandomVictim(pathsToView.get(victimDirIdx));
		}
		
		String victimName = victim.getName();
		String victimAbsPath = victim.getAbsolutePath();
		try {
			if (!victim.isDirectory()) {
				switch(victimName.substring(victimName.lastIndexOf('.')).toLowerCase()) {
					case ".wav", ".mp3", ".flac", ".ogg":
						specializedVictim = new Music(victimAbsPath);
						break;
					case ".mp4", ".mov", ".avi", ".mkv", ".mpg", ".mpeg", ".wmv":
						specializedVictim = new Vids(victimAbsPath);
						break;
					case ".lnk":
						specializedVictim = new Shortcut(victimAbsPath);
						break;
					case ".jpg", ".jpeg", ".png", ".gif", ".webp", ".raw", ".bmp", ".heic", ".heif":
						specializedVictim = new ImageFile(victimAbsPath);
						break;
					case ".exe", ".java", ".javac", ".msi", ".cmd", ".bat", ".com":
						specializedVictim = new EXEFile(victimAbsPath);
						break;
					default:
						specializedVictim = new Docs(victimAbsPath);
						break;
				}
				return;
			}
			
			specializedVictim = new FolderFile(victimAbsPath);
		}
		catch (Exception e) {
			System.out.println("Preparing victim file failed: " + e.toString());
			for (StackTraceElement s : e.getStackTrace()) System.out.println(s);
			System.exit(0);
		}
	}
	
	/**
	 * Chooses a random victim within the file tree
	 * @param pathToView A specific branch to explore in file tree
	 */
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
				
				//this method is written with ChatGPT
				@Override
				public FileVisitResult preVisitDirectory(Path dir, BasicFileAttributes attrs) {
					if (Math.random() < 0.08) {
						victim = new File(dir.toAbsolutePath().toString());
						return FileVisitResult.TERMINATE;
						}
					victim = new File(dir.toAbsolutePath().toString());
					return FileVisitResult.CONTINUE;
				}
			});
			
			if (victim == null) throw new Exception("error with file traversal");
		} catch (Exception e) {
			System.out.println("An error has occurred while searching for victim: " + e.toString());
		}
	}
	
	/**
	 * gets the file to be deleted
	 * @return absolute path of file to be deleted
	 */
	private String getVictim() {
		if (specializedVictim == null) return null;
		return specializedVictim.getAbsolutePath();
	}
	
	/**
	 * the main driver of the game
	 * @throws Exception for file I/O errors
	 */
	private void gameLoop() throws Exception {
		System.out.println("guess the file path. The only advice I would give is using an absolute one ◕‿↼");
		String guess = input.nextLine();
		if (victim.getAbsolutePath().equals(new File(guess).getAbsolutePath())) {
			System.out.println("You won!!");
			System.out.println("Looks like" + specializedVictim.getName() + "won't get deleted... for now...");
			playing = false;
		}
		else if (--lives <= 0) {
			System.out.println("Looks like YOU LOST!");
			System.out.println(specializedVictim.getAbsolutePath() + " came out of hiding, and now it will disappear forever ヾ(＾∇＾)");
			if (victim.isDirectory())
				Files.walkFileTree(Path.of(victim.getAbsolutePath()), new SimpleFileVisitor<Path>() {
					@Override
					public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) {
						File old = new File(file.toAbsolutePath().toString());
						if (player.getAccountFilePaths().contains(old.getAbsolutePath())) {
							player.removePath(old);
						}
						
						old.delete();
						
						return FileVisitResult.CONTINUE;
					}
					
					@Override
					public FileVisitResult postVisitDirectory(Path dir, IOException exc) throws IOException {
						if (exc != null) throw exc;
						
						File old = new File(dir.toAbsolutePath().toString());
						if (player.getAccountFilePaths().contains(old.getAbsolutePath())) {
							player.removePath(old);
						}
						old.delete();
						
						return FileVisitResult.CONTINUE;
					}
					
					@Override
					public FileVisitResult visitFileFailed(Path file, IOException exc) throws IOException {
						return FileVisitResult.CONTINUE;
					}
				});
			else
				victim.delete();
			playing = false;
		}
		else {
			System.out.println("Oooh, looks like you got it wrong :(");
			System.out.println("Let me give you a hint: ");
			System.out.println(specializedVictim.getCurrentHintDescription());
			System.out.println();
		}
		System.out.println("You have " + lives + " lives remaining.");
		//logic for if  statement to see if the path location matches the victim location
		//most likely I will be using absolute path to see if it works or not.
		//if the user guessed correctly they win, their stats are printed, and the program asks if they would
		//like to play again.
		//Otherwise the user loses a life.
		//playing is false when the lives is less than or equal to 0 or when the player gets correct guess.
		//Before the file is deleted, record its stats with the setPlayerStats method.
	}
}