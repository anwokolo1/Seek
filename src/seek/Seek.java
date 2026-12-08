/*
Author: Analeigh Nwokolo
Date: 11/10/2026
Program: Seek
Purpose: run the Seek game loop

I have only used resources indicated that are allowable.
The work submitted is our, and only our work.
Signature: Analeigh Nwokolo, Chandler Thompson, Daniel Smith
Date: 11/30/2026

Mrs. Keller is the best teacher :>!
*/

package seek;

import java.util.Scanner;

public class Seek {
	public static void main(String[] args) {
		GameManager game;
		Scanner input = new Scanner(System.in);
		System.out.println("Let's play a game of hide and seek!");
		System.out.println("Let's log you in first ;)\n");
		
		System.out.print("Please enter your account name: ");
		String accountName = input.nextLine().trim();
		System.out.println();
		
		System.out.println("Please enter your password: ");
		String password = input.nextLine().trim();
		System.out.println();
		
		
		Account user = new Account(accountName, password, input);
		
		game = new GameManager(user, input);
		
		do {
			try {
				game.start();
				System.out.println("Do you want to play again with the same settings (Adapted to any loss)?");
				System.out.println("Type 6 for no: ");
				String userInput = input.nextLine().trim().toLowerCase();
				if (userInput.equals("6")) System.exit(0); 
			}
			catch (Exception e) {
				System.out.println("An unhandled exception has occurred: " + e.toString());
				for (StackTraceElement s : e.getStackTrace())
					System.out.println(s);
				System.out.println("Exiting program...");
				System.exit(0);
			}
		} while (true);
		
	}
}

