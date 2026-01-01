<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="utf-8">
	<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Login</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="bg-light">

<div class="container mt-5">
<div class="card p-4 shadow col-md-6 offset-md-3">

<h3 class="text-center">Customer Login</h3>

<form action="LoginServlet" method="post">

    <label>Username</label>
    <input type="text" name="username" class="form-control" required><br>

    <label>Password</label>
    <input type="password" name="password" class="form-control" required><br>

    <button class="btn btn-primary w-100">Login</button>

</form>

<a href="register.jsp" class="btn btn-link mt-3">Create New Account</a>

</div>
</div>

</body>
</html>
