<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<%
    String accNo = request.getParameter("accountNumber");
    String amount = request.getParameter("amount");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="utf-8">
	<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Withdraw Success</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="bg-light">

<div class="container mt-5">
    <div class="card p-4 shadow">

        <h2 class="text-center text-success">Withdrawal Successful</h2>

        <p><strong>Account:</strong> <%= accNo %></p>
        <p><strong>Withdrawn Amount:</strong> ₹ <%= amount %></p>

        <a href="AccountDetailsServlet?accountNumber=<%= accNo %>" class="btn btn-primary w-100 mt-3">Back to Account</a>
        <a href="index.jsp" class="btn btn-secondary w-100 mt-2">Home</a>

    </div>
</div>

</body>
</html>
