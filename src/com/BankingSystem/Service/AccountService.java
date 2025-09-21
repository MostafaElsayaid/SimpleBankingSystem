package com.BankingSystem.Service;

import com.BankingSystem.model.Account;

public interface AccountService {
	  
	  Account login(String userName , String password);
	  boolean createAccount(Account acc);
	  
	  
	  

}

