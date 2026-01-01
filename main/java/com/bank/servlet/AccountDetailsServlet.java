package com.bank.servlet;

import java.io.IOException;

import com.bank.dao.AccountDAO;
import com.bank.model.Account;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/AccountDetailsServlet")
public class AccountDetailsServlet extends HttpServlet {
    private AccountDAO dao = new AccountDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String accNo = req.getParameter("accountNumber");
        if (accNo == null || accNo.trim().isEmpty()) {
            req.setAttribute("error", "Account number missing.");
            req.getRequestDispatcher("error.jsp").forward(req, resp);
            return;
        }
        Account account = dao.findByAccountNumber(accNo);
        if (account == null) {
            req.setAttribute("error", "Account not found.");
            req.getRequestDispatcher("error.jsp").forward(req, resp);
            return;
        }
        req.setAttribute("account", account);
        req.getRequestDispatcher("accountDetails.jsp").forward(req, resp);
    }
}
