package main;

import java.util.Scanner;

import com.BankingSystem.Controller.AccountController;

public class main {
	public static void systemInterface() {
		System.out.println("Welcome to ElMostafa Bank ");
		System.out.println(" 1- Create Account");
		System.out.println(" 2- login Account");
		System.out.println(" 3- Exit");
		
	}

	public static void main(String[] args) {
		
		while(true) {
			systemInterface();
			Scanner scanner = new Scanner(System.in);
			int chooise = scanner.nextInt();
			
			switch (chooise){
			case 1: {
				AccountController.createAccount();
				break;
				
			}
			case 2: {
				AccountController.login();
				break;
				
			}
			
			case 3: {
				break;
			}
			default:
				throw new IllegalArgumentException("Unexpected value: " + chooise);
			}
			
			if(chooise == 3) {
				System.out.println("Thank you for choosing us ");
				break;
			}
			
			
		}
		
	}

}
