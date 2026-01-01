<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Create Account</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="bg-light">

<div class="container mt-5">
    <div class="card p-4 shadow">

        <h2 class="text-center mb-4">Create New Account</h2>

        <form action="CreateAccountServlet" method="post">

            <label class="form-label">Account Number</label>
            <input type="text" name="accountNumber" class="form-control" required><br>

            <label class="form-label">Account Type</label>
            <select name="accountType" id="accType" class="form-select" onchange="toggleFields()" required>
                <option value="">--Select--</option>
                <option value="SAVINGS">Savings</option>
                <option value="CURRENT">Current</option>
            </select>
            <br>

            <label class="form-label">Initial Balance</label>
            <input type="number" step="0.01" name="balance" class="form-control" required><br>

            <!-- Savings Fields -->
            <div id="savingsFields" style="display:none;">
                <label class="form-label">Interest Rate (%)</label>
                <input type="number" step="0.01" name="interestRate" class="form-control"><br>
            </div>

            <!-- Current Fields -->
            <div id="currentFields" style="display:none;">
                <label class="form-label">Overdraft Limit (₹)</label>
                <input type="number" step="0.01" name="overdraftLimit" class="form-control"><br>
            </div>

            <button class="btn btn-success w-100">Create Account</button>

        </form>

        <hr>
        <a href="index.jsp" class="btn btn-secondary w-100">Back</a>

    </div>
</div>

<script>
function toggleFields(){
    var t = document.getElementById("accType").value;
    document.getElementById("savingsFields").style.display = (t === 'SAVINGS') ? 'block' : 'none';
    document.getElementById("currentFields").style.display = (t === 'CURRENT') ? 'block' : 'none';
}
</script>

</body>
</html>
