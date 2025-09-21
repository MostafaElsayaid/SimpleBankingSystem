package com.BankingSystem.Controller;

import java.util.Scanner;

import com.BankingSystem.Service.AccountService;
import com.BankingSystem.Service.AccountServiceImpl;
import com.BankingSystem.Service.BankService;
import com.BankingSystem.Service.BankServiceImpl;
import com.BankingSystem.model.Account;

public class AccountController {
	  
	
	public static void createAccount() {
		boolean created = false;
		Scanner scanner = new Scanner(System.in);
		System.out.println("------------> Create Account <------------");
		System.out.println(" >>>>>Enter username <<<<<");
		String username = scanner.next();
		System.out.println(" >>>>>Enter passwordd <<<<<");
		String password = scanner.next();
		System.out.println(" >>>>>Enter balance <<<<<");
		int balance = scanner.nextInt();
		if(username!= null && password.length() > 3 && balance > 0) {
			Account acc = new Account(username, password, balance);
			AccountService accService = new AccountServiceImpl();
			created = accService.createAccount(acc);
		}
		if(created) {
			System.out.println("===========>> Account created successfully <<===========");
		}else {
			System.out.println("===========>> Error while creating Account <<===========");
		}
		
	}
	
	
	
	public static void login() {
		Account loginAccount = null;
		Scanner scanner = new Scanner(System.in);
		System.out.println("------------> Login <------------");
		System.out.println(" >>>>>Enter username <<<<<");
		String username = scanner.next();
		System.out.println(" >>>>>Enter passwordd <<<<<");
		String password = scanner.next();
		
		AccountService accService = new AccountServiceImpl();
		loginAccount = accService.login(username,password);
		if(loginAccount!=null) {
			System.out.println("==============>>> Loged in successfully <<<==============");
			System.out.println("=======> Welcome back " + loginAccount.getUserName() + "! <=======");
			System.out.println(" 1 - deposit ");
			System.out.println(" 2 - withdraw ");
			System.out.println(" 3 - transfare Money  ");
			System.out.println(" 4 - Show Balance");
			BankService bs = new BankServiceImpl(loginAccount);
			int chooise = scanner.nextInt();
			switch (chooise) {
			case 1: {
				System.out.println("Enter ammount of money");
				int ammount = scanner.nextInt();
				if(ammount > 50) {
					bs.deposite(ammount);
				}else {
					System.out.println("========> Invalid ammount <=========");
				}
				
				break;
			}
			case 2: {
				System.out.println("Enter ammount of money");
				int ammount = scanner.nextInt();
				bs.withdraw(ammount);
				break;
			}
			case 3: {
				System.out.println("Enter Account Name");
				String accName = scanner.next();
				System.out.println("Enter ammount of money");
				int ammount = scanner.nextInt();
				bs.transferMoney(accName,ammount);
				break;
			}
			case 4: {
				System.out.println("Welcome " + loginAccount.getUserName());
				bs.viewBalance();
				break;
			}
			default:
				throw new IllegalArgumentException("Unexpected value: " + chooise);
			}
			
		}else {
			System.out.println("Error while loging in ");
		}

	}
	
	
	
	
	    
}
