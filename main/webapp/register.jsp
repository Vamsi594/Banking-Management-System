<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@page import="java.sql.*, com.bank.dao.DBConnection"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="utf-8">
	<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Register Customer</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="bg-light">
<div class="container mt-5">
<div class="card p-4 shadow">

<h3 class="text-center mb-4">Customer Registration</h3>

<form action="RegisterCustomerServlet" method="post">

    <label class="form-label">Select Account ID</label>
    <select name="account_id" class="form-select" required>
        <%
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT id, account_number FROM accounts");
            while(rs.next()) {
        %>
        <option value="<%= rs.getInt("id") %>">
            <%= rs.getInt("id") %> - <%= rs.getString("account_number") %>
        </option>
        <% } %>
    </select><br>

    <label>First Name</label>
    <input type="text" name="firstName" class="form-control" required><br>

    <label>Last Name</label>
    <input type="text" name="lastName" class="form-control" required><br>

    <label>Phone</label>
    <input type="text" name="phone" class="form-control"><br>

    <label>Username</label>
    <input type="text" name="username" class="form-control" required><br>

    <label>Password</label>
    <input type="password" name="password" class="form-control" required><br>

    <button class="btn btn-success w-100">Register</button>

</form>

</div>
</div>
</body>
</html>
