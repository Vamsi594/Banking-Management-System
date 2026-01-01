<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="utf-8">
	<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Deposit Amount</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="bg-light">

<%
    String accNo = request.getParameter("accountNumber");
%>

<div class="container mt-5">
    <div class="card p-4 shadow">

        <h2 class="text-center">Deposit Money</h2>

        <form action="DepositServlet" method="post">

            <label class="form-label">Account Number</label>
            <input type="text" name="accountNumber" value="<%= accNo %>" readonly class="form-control"><br>

            <label class="form-label">Deposit Amount (₹)</label>
            <input type="number" step="0.01" name="amount" class="form-control" required><br>

            <button class="btn btn-primary w-100">Deposit</button>

        </form>

        <hr>
        <a href="AccountDetailsServlet?accountNumber=<%= accNo %>" class="btn btn-secondary w-100">Back</a>

    </div>
</div>

</body>
</html>
