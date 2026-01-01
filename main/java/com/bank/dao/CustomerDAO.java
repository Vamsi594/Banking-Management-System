package com.bank.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.bank.model.Customer;

public class CustomerDAO {

    public boolean addCustomer(Customer c) {
        String sql = "INSERT INTO customers(account_id, first_name, last_name, phone_number, username, password) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, c.getAccountId());
            ps.setString(2, c.getFirstName());
            ps.setString(3, c.getLastName());
            ps.setString(4, c.getPhoneNumber());
            ps.setString(5, c.getUsername());
            ps.setString(6, c.getPassword());

            return ps.executeUpdate() > 0;

        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }

    public Customer login(String username, String password) {
    	 String sql = "SELECT * FROM customers WHERE username=? AND password=?";

    	    try (Connection con = DBConnection.getConnection();
    	         PreparedStatement ps = con.prepareStatement(sql)) {

    	        ps.setString(1, username);
    	        ps.setString(2, password);

    	        ResultSet rs = ps.executeQuery();

    	        if (rs.next()) {
    	            Customer c = new Customer();
//    	            c.setId(rs.getInt("id"));
    	            c.setAccountId(rs.getInt("account_id"));
    	            c.setFirstName(rs.getString("first_name"));
    	            c.setLastName(rs.getString("last_name"));
    	            c.setPhoneNumber(rs.getString("phone_number"));
    	            c.setUsername(rs.getString("username"));
    	            c.setPassword(rs.getString("password"));
    	            return c;
    	        }

    	    } catch (Exception e) { 
    	        e.printStackTrace(); 
    	    }

    	    return null;
    }
}
