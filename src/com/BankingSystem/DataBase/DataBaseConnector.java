package com.BankingSystem.DataBase;

import java.sql.Connection;
import java.sql.DriverManager;

public class DataBaseConnector {
	
	private Connection con;
	
	private DataBaseConnector() {
	}
	public static DataBaseConnector createConnection() {
		return new DataBaseConnector();
	}
	
	public Connection getConnection() {
		try {
			System.out.println("Here");
			String driverClassName
            = "oracle.jdbc.OracleDriver"; 
	        String url
	            = "jdbc:oracle:thin:@//localhost:1521/ORCLPDB"; 
	        String user = "hr";       
	        String pass = "hr";  
	        System.out.println("kkkkk");
	        try {
	            Class.forName(driverClassName);
	            System.out.println("Driver loaded successfully!");
	        } catch (ClassNotFoundException e) {
	            e.printStackTrace();
	        }
	        con = DriverManager.getConnection(url, user, pass);
	        
	        System.out.println("connection created successfully");
		} catch (Exception e) {
			
			e.printStackTrace();


		}
		return con;
	}

}
