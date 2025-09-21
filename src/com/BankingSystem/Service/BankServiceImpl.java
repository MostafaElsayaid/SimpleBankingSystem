package com.BankingSystem.Service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.BankingSystem.DataBase.DataBaseConnector;
import com.BankingSystem.model.Account;

public class BankServiceImpl implements BankService{
	
	Account acc;
	DataBaseConnector con = DataBaseConnector.createConnection();
	Connection connection = con.getConnection();
	
	

	public BankServiceImpl(Account acc) {
		this.acc = acc;
	}

	@Override
	public void viewBalance() {
		System.out.println("Your balance is :");
		System.out.println(acc.getBalance() + "$");
		
	}

	@Override
	public boolean transferMoney(String accName, int ammount) {
		String sql = "SELECT accountID, userName, balance FROM ACCOUNT WHERE userName = ?";
		try {
			PreparedStatement stmt = connection.prepareStatement(sql);
			stmt.setString(1, accName);
			ResultSet rs = stmt.executeQuery();
			if(rs.next()) {
				  int id = rs.getInt("accountID");
				  System.out.println("*************"+id);
				  String userName = rs.getString("userName");
				  int balance = rs.getInt("balance");
				  Account recAcc = new Account();
				  recAcc.setBalance(balance);
				  recAcc.setId(id);
				  recAcc.setUserName(userName);
				  withdraw(ammount);
				  
				  String secSql = "UPDATE ACCOUNT SET balance = balance + ? WHERE accountID = ?";
				  try {
					  PreparedStatement secStmt = connection.prepareStatement(secSql);
					  secStmt.setInt(1, ammount);
					  secStmt.setInt(2, recAcc.getId());
					  secStmt.executeUpdate();
				} catch (Exception e) {
					e.printStackTrace();
				}
				 
				  
				  System.out.println("Transfer completed successfully ");
				  return true;
				  
			}else {
				System.out.println("There is no Account with name " + accName);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public void deposite(int ammount) {
		String sql = "UPDATE ACCOUNT SET balance = balance + ? WHERE accountID = ?";
		try {
			PreparedStatement stmt = connection.prepareStatement(sql);
			stmt.setInt(1, ammount);
			stmt.setInt(2, acc.getId());
			
			stmt.executeUpdate();
			System.out.println("======>"+ammount + "added to your Account successfully <=======");
			
		} catch (SQLException e) {
			System.out.println("=======> Cannot deposit <=======");
			e.printStackTrace();
		}
		// TODO Auto-generated method stub
		
	}

	@Override
	public void withdraw(int ammount) {
		if(ammount > acc.getBalance()) {
			System.out.println("Invaild funds");
		}else {
			String sql = "UPDATE ACCOUNT SET balance = balance - ? WHERE accountID = ?";
			try {
				PreparedStatement stmt = connection.prepareStatement(sql);
				stmt.setInt(1, ammount);
				stmt.setInt(2, acc.getId());
				
				stmt.executeUpdate();
				System.out.println("======>"+ammount + "withdrawed from your Account successfully <=======");
				
			} catch (SQLException e) {
				System.out.println("=======> Cannot withdraw <=======");
				e.printStackTrace();
			}
		}
		
	}

}
