package com.BankingSystem.model;

import java.util.Date;

public class Transction {
      private int transctionID;
      private float moneyAmount;
      private int senderID;
      private int receiverID;
      private Date transctionDate;
	public Transction(int transctionID, float moneyAmount, int senderID, int receiverID, Date transctionDate) {
		super();
		this.transctionID = transctionID;
		this.moneyAmount = moneyAmount;
		this.senderID = senderID;
		this.receiverID = receiverID;
		this.transctionDate = transctionDate;
	}
	public Transction() {
		super();
	}
	public int getTransctionID() {
		return transctionID;
	}
	public void setTransctionID(int transctionID) {
		this.transctionID = transctionID;
	}
	public float getMoneyAmount() {
		return moneyAmount;
	}
	public void setMoneyAmount(float moneyAmount) {
		this.moneyAmount = moneyAmount;
	}
	public int getSenderID() {
		return senderID;
	}
	public void setSenderID(int senderID) {
		this.senderID = senderID;
	}
	public int getReceiverID() {
		return receiverID;
	}
	public void setReceiverID(int receiverID) {
		this.receiverID = receiverID;
	}
	public Date getTransctionDate() {
		return transctionDate;
	}
	public void setTransctionDate(Date transctionDate) {
		this.transctionDate = transctionDate;
	}
      
      
      
}
