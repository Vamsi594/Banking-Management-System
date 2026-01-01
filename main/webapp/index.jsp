<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    // LOGIN PROTECTION
    if (session.getAttribute("customer") == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
	<meta charset="utf-8">
	<meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Banking App</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="bg-light">

<div class="container mt-5">
    <div class="card p-4 shadow">

        <!-- Logout Button (Top Right) -->
        <div class="d-flex justify-content-end mb-3">
            <a href="login.jsp" class="btn btn-danger">Logout</a>
        </div>

        <h1 class="text-center mb-4"> Banking Application</h1>

        <ul class="list-group">
            <li class="list-group-item">
                <a href="createAccount.jsp" class="btn btn-primary w-100">Create Account</a>
            </li>

            <li class="list-group-item">
                <form action="AccountDetailsServlet" method="get" class="d-flex">
                    <input type="text" class="form-control me-2" name="accountNumber" placeholder="Enter Account Number" required>
                    <button class="btn btn-success">View</button>
                </form>
            </li>
        </ul>

    </div>
</div>

</body>
</html>
