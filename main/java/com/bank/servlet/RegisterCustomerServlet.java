package com.bank.servlet;

import java.io.IOException;

import com.bank.dao.CustomerDAO;
import com.bank.model.Customer;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/RegisterCustomerServlet")
public class RegisterCustomerServlet extends HttpServlet {

    private CustomerDAO dao = new CustomerDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        Customer c = new Customer();
        c.setAccountId(Integer.parseInt(req.getParameter("account_id")));
        c.setFirstName(req.getParameter("firstName"));
        c.setLastName(req.getParameter("lastName"));
        c.setPhoneNumber(req.getParameter("phone"));
        c.setUsername(req.getParameter("username"));
        c.setPassword(req.getParameter("password"));

        boolean ok = dao.addCustomer(c);

        if (ok) {
            resp.sendRedirect("login.jsp?msg=registered");
        } else {
            req.setAttribute("error","Registration failed. Try again.");
            req.getRequestDispatcher("error.jsp").forward(req, resp);
        }
    }
}
