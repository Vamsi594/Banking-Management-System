<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.bank.model.Account" %>

<%
    Account acc = (Account) request.getAttribute("account");
    if (acc == null) {
        request.setAttribute("error", "Account details not found.");
        request.getRequestDispatcher("error.jsp").forward(request, response);
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
	<meta charset="utf-8">
	<meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Account Details</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<div class="container mt-5">
    <div class="card p-4 shadow-lg">

        <h2 class="text-center mb-4">Account Details</h2>

        <p><strong>Account Number:</strong> <%= acc.getAccountNumber() %></p>
        <p><strong>Account Type:</strong> <%= acc.getAccountType() %></p>
        <p><strong>Balance:</strong> ₹ <%= acc.getBalance() %></p>

        <% if ("SAVINGS".equalsIgnoreCase(acc.getAccountType())) { %>
            <p><strong>Interest Rate:</strong> <%= (acc.getInterestRate() == null ? "N/A" : acc.getInterestRate()) %> %</p>
        <% } else { %>
            <p><strong>Overdraft Limit:</strong> ₹ <%= (acc.getOverdraftLimit() == null ? "N/A" : acc.getOverdraftLimit()) %></p>
        <% } %>

        <hr>

        <!-- Deposit Button -->
        <form action="deposit.jsp" method="get" class="mb-3">
            <input type="hidden" name="accountNumber" value="<%= acc.getAccountNumber() %>">
            <button class="btn btn-primary w-100">Deposit Money</button>
        </form>

        <!-- Withdraw Button -->
        <form action="withdraw.jsp" method="get">
            <input type="hidden" name="accountNumber" value="<%= acc.getAccountNumber() %>">
            <button class="btn btn-danger w-100">Withdraw Money</button>
        </form>

        <hr>
        <a href="index.jsp" class="btn btn-secondary w-100">Back to Home</a>

    </div>
</div>

</body>
</html>
