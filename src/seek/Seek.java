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
		Scanner input = new Scanner(System.in);
		
		System.out.println("Please enter your account name: ");
		String accountName = input.nextLine().trim();
		
		System.out.println("Please enter your password: ");
		String password = input.nextLine().trim();
		
		Account user = new Account(accountName, password, input);
		
		
		user.accountLoginInfo(user.getAccountName(), user.getPassword(), input);
	}
}

