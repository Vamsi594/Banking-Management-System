package com.bank.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
	private static final String URL = "jdbc:mysql://localhost:3306/banking_app";
    private static final String USER = "root";
    private static final String PASS = "root";

    static Connection con;

    public static Connection getConnection() throws SQLException {
    	
    	 try {
             Class.forName("com.mysql.cj.jdbc.Driver");
             con=DriverManager.getConnection(URL, USER, PASS);
         } catch (ClassNotFoundException e) {
             e.printStackTrace();
         }
        return con;
    }
}
