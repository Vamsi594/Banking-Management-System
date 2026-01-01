<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<%
    String err = (String) request.getAttribute("error");
    if (err == null) { err = "An error occurred."; }
%>
<html>
<head>
	<meta charset="utf-8">
	<meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Error</title>

    <!-- Bootstrap CDN -->
    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">

</head>
<body class="bg-light">

<div class="container mt-5">
    <div class="col-md-6 offset-md-3">
        <div class="card shadow-lg border-danger">
            <div class="card-header bg-danger text-white text-center">
                <h3>Error</h3>
            </div>

            <div class="card-body text-center">
                <p class="text-danger fs-5 fw-bold"><%= err %></p>

                <a href="index.jsp" class="btn btn-primary mt-3">
                    ⬅ Back to Home
                </a>
            </div>
        </div>
    </div>
</div>

</body>
</html>
