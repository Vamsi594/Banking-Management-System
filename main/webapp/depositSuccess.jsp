<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<%
    String accNo = request.getParameter("accountNumber");
    String amount = request.getParameter("amount");
%>
<html>
<head>
	<meta charset="utf-8">
	<meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Deposit Success</title>

    <!-- Bootstrap CDN -->
    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">

</head>
<body class="bg-light">

<div class="container mt-5">
    <div class="col-md-6 offset-md-3">
        <div class="card shadow-lg">
            <div class="card-header bg-success text-white text-center">
                <h3>Deposit Successful</h3>
            </div>

            <div class="card-body text-center">
                <p class="fs-5"><strong>Account:</strong> <%= accNo %></p>
                <p class="fs-5"><strong>Deposited Amount:</strong> ₹<%= amount %></p>

                <div class="mt-4">
                    <a href="AccountDetailsServlet?accountNumber=<%= accNo %>" class="btn btn-success me-2">
                        🔙 Back to Account
                    </a>

                    <a href="index.jsp" class="btn btn-primary">
                        🏠 Home
                    </a>
                </div>
            </div>

        </div>
    </div>
</div>

</body>
</html>
