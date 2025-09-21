package com.BankingSystem.Service;

public interface BankService {
	void deposite(int ammount);
	void withdraw(int ammount);
	void viewBalance();
	boolean transferMoney(String accName , int ammount);
}
