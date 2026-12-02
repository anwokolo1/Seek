package seek;

import java.util.Scanner;

public class Seek {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		System.out.println("Please enter your login Info: ");
		
		Account user = new Account(input.next(), input.next(), input);
		
		
		user.accountLoginInfo(user.getAccountName(), user.getPassword(), input);
	}
}
