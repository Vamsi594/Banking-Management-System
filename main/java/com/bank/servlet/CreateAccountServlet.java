package com.bank.servlet;

import java.io.IOException;

import com.bank.dao.AccountDAO;
import com.bank.model.Account;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/CreateAccountServlet")
public class CreateAccountServlet extends HttpServlet {

    private AccountDAO dao = new AccountDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String accNo = req.getParameter("accountNumber");
        String accType = req.getParameter("accountType"); // SAVINGS or CURRENT
        String balanceStr = req.getParameter("balance");

        // basic server-side validation:
        if (accNo == null || accNo.trim().isEmpty() || accType == null || balanceStr == null) {
            req.setAttribute("error", "Account details are missing or invalid.");
            req.getRequestDispatcher("error.jsp").forward(req, resp);
            return;
        }

        double balance;
        try {
            balance = Double.parseDouble(balanceStr);
            if (balance < 0) throw new NumberFormatException("Negative");
        } catch (NumberFormatException e) {
            req.setAttribute("error", "Initial balance must be a non-negative number.");
            req.getRequestDispatcher("error.jsp").forward(req, resp);
            return;
        }

        Double interest = null;
        Double overdraft = null;
        if ("SAVINGS".equalsIgnoreCase(accType)) {
            try {
                String ir = req.getParameter("interestRate");
                if (ir != null && !ir.trim().isEmpty()) interest = Double.parseDouble(ir);
            } catch (NumberFormatException e) {
                req.setAttribute("error", "Interest rate is invalid.");
                req.getRequestDispatcher("error.jsp").forward(req, resp);
                return;
            }
        } else if ("CURRENT".equalsIgnoreCase(accType)) {
            try {
                String od = req.getParameter("overdraftLimit");
                if (od != null && !od.trim().isEmpty()) overdraft = Double.parseDouble(od);
            } catch (NumberFormatException e) {
                req.setAttribute("error", "Overdraft limit is invalid.");
                req.getRequestDispatcher("error.jsp").forward(req, resp);
                return;
            }
        }

        Account account = new Account(accNo, accType.toUpperCase(), balance, interest, overdraft);
        boolean created = dao.createAccount(account);
        if (created) {
        	resp.sendRedirect("AccountDetailsServlet?accountNumber=" + accNo);
//            resp.sendRedirect("accountDetails?accountNumber=" + accNo);
        } else {
            req.setAttribute("error", "Unable to create account. Account number may already exist.");
            req.getRequestDispatcher("error.jsp").forward(req, resp);
        }
    }
}
