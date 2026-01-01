package com.bank.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;

import com.bank.model.Account;

public class AccountDAO {

    public boolean createAccount(Account account) {
        String sql = "INSERT INTO accounts (account_number, account_type, balance, interest_rate, overdraft_limit) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, account.getAccountNumber());
            ps.setString(2, account.getAccountType());
            ps.setDouble(3, account.getBalance());
            if (account.getInterestRate() != null) {
                ps.setDouble(4, account.getInterestRate());
            } else {
                ps.setNull(4, Types.DOUBLE);
            }
            if (account.getOverdraftLimit() != null) {
                ps.setDouble(5, account.getOverdraftLimit());
            } else {
                ps.setNull(5, Types.DOUBLE);
            }
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public Account findByAccountNumber(String accNo) {
        String sql = "SELECT * FROM accounts WHERE account_number = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, accNo);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Account acc = new Account();
                    acc.setId(rs.getInt("id"));
                    acc.setAccountNumber(rs.getString("account_number"));
                    acc.setAccountType(rs.getString("account_type"));
                    acc.setBalance(rs.getDouble("balance"));
                    double ir = rs.getDouble("interest_rate");
                    if (!rs.wasNull()) acc.setInterestRate(ir);
                    double od = rs.getDouble("overdraft_limit");
                    if (!rs.wasNull()) acc.setOverdraftLimit(od);
                    return acc;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean updateBalance(String accNo, double newBalance) {
        String sql = "UPDATE accounts SET balance = ? WHERE account_number = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, newBalance);
            ps.setString(2, accNo);
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
