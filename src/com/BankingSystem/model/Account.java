package com.BankingSystem.model;

import java.util.ArrayList;
import java.util.List;

public class Account {
	
	private int id;
	private String userName;
	private String password;
	private int balance;
	private ArrayList<Integer> transctions;
	public Account() {
		super();
	}
	public Account(String userName, String password, int balance) {
		super();
		this.userName = userName;
		this.password = password;
		this.balance = balance;
	}
	public Account(int id, String userName, String password, int balance, ArrayList<Integer> transctions) {
		super();
		this.id = id;
		this.userName = userName;
		this.password = password;
		this.balance = balance;
		this.transctions = transctions;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public int getBalance() {
		return balance;
	}
	public void setBalance(int balance) {
		this.balance = balance;
	}
	public ArrayList<Integer> getTransctions() {
		return transctions;
	}
	public void setTransctions(ArrayList<Integer> transctions) {
		this.transctions = transctions;
	}
	@Override
	public String toString() {
		return "Account [id=" + id + ", userName=" + userName + ", password=" + password + ", balance=" + balance
				+ ", transctions=" + transctions + "]";
	}
	
	
	

}
