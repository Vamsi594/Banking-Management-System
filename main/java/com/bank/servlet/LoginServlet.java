package com.bank.servlet;

import java.io.IOException;

import com.bank.dao.CustomerDAO;
import com.bank.model.Customer;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    private CustomerDAO dao = new CustomerDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String username = req.getParameter("username");
        String password = req.getParameter("password");

        Customer c = dao.login(username, password);
//        System.out.println(c);
        if (c != null) {
            HttpSession session = req.getSession();
            session.setAttribute("customer", c);
            resp.sendRedirect("index.jsp");
        } else {
            req.setAttribute("error", "Invalid username or password!");
            req.getRequestDispatcher("register.jsp").forward(req, resp);
        }
    }
}
