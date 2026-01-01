package com.bank.servlet;

import java.io.IOException;

import com.bank.dao.AccountDAO;
import com.bank.model.Account;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/WithdrawServlet")
public class WithdrawServlet extends HttpServlet {
    private AccountDAO dao = new AccountDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String accNo = req.getParameter("accountNumber");
        String amtStr = req.getParameter("amount");

        if (accNo == null || amtStr == null) {
            req.setAttribute("error", "Missing parameters.");
            req.getRequestDispatcher("error.jsp").forward(req, resp);
            return;
        }

        double amount;
        try {
            amount = Double.parseDouble(amtStr);
            if (amount <= 0) {
                req.setAttribute("error", "Withdraw amount must be positive.");
                req.getRequestDispatcher("error.jsp").forward(req, resp);
                return;
            }
        } catch (NumberFormatException e) {
            req.setAttribute("error", "Withdraw amount is invalid.");
            req.getRequestDispatcher("error.jsp").forward(req, resp);
            return;
        }

        Account acc = dao.findByAccountNumber(accNo);
        if (acc == null) {
            req.setAttribute("error", "Account not found.");
            req.getRequestDispatcher("error.jsp").forward(req, resp);
            return;
        }

        double available = acc.getBalance();
        if ("CURRENT".equalsIgnoreCase(acc.getAccountType()) && acc.getOverdraftLimit() != null) {
            available = acc.getBalance() + acc.getOverdraftLimit();
        }

        if (amount > available) {
            req.setAttribute("error", "Insufficient funds or overdraft limit exceeded.");
            req.getRequestDispatcher("error.jsp").forward(req, resp);
            return;
        }

        double newBalance = acc.getBalance() - amount;
        boolean ok = dao.updateBalance(accNo, newBalance);
        if (ok) {
            // On successful withdrawal, redirect to a different page (per requirement).
             resp.sendRedirect("withdrawSuccess.jsp?accountNumber=" + accNo + "&amount=" + amount);
//        	resp.sendRedirect("AccountDetailsServlet?accountNumber=" + accNo);
        } else {
            req.setAttribute("error", "Unable to update balance.");
            req.getRequestDispatcher("error.jsp").forward(req, resp);
        }
    }
}
