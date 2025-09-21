package com.BankingSystem.Service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.BankingSystem.DataBase.DataBaseConnector;
import com.BankingSystem.model.Account;

public class AccountServiceImpl implements AccountService{
	
	DataBaseConnector con = DataBaseConnector.createConnection();
	Connection connection = con.getConnection();

	@Override
	public Account login(String userName, String password) {
		Account acc = new Account();
		String sql = "SELECT accountID, userName, password, balance FROM ACCOUNT WHERE userName=? AND password=?";
		try {
			PreparedStatement stmt = connection.prepareStatement(sql);
			stmt.setString(1, userName);
			stmt.setString(2, password);
			
			ResultSet rs = stmt.executeQuery();
			while(rs.next()) {
				acc.setUserName(rs.getString("userName"));
				acc.setPassword(rs.getString("password"));
				acc.setBalance(rs.getInt("balance"));
				acc.setId(rs.getInt("accountID"));
			}
			return acc;
		} catch (SQLException e) {
			System.out.println("Error while logging in ");
			e.printStackTrace();
		}
		return null;
	}

	
	@Override
	public boolean createAccount(Account acc) {
		String sql = "INSERT INTO ACCOUNT (userName , password , balance ) VALUES (?,?,?) ";
				
		try {
			PreparedStatement stmt = connection.prepareStatement(sql);
			stmt.setString(1, acc.getUserName());
			stmt.setString(2, acc.getPassword());
			stmt.setInt(3, acc.getBalance());
			
			stmt.executeUpdate();
			
			return true;
		} catch (SQLException e) {
			System.out.println("Error in creating new account");
			e.printStackTrace();
		}
		return false;
	}
	



	

}
