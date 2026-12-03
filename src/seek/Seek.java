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
