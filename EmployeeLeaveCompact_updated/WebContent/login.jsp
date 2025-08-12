<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
<title>Login - ELM</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="container mt-5">
<h2>Employee Leave Management</h2>
<form method="post" action="main">
    <input type="hidden" name="action" value="login">
    <div class="mb-3"><input name="email" class="form-control" placeholder="Email" required></div>
    <div class="mb-3"><input name="password" type="password" class="form-control" placeholder="Password" required></div>
    <button class="btn btn-primary">Login</button>
    <div class="text-danger">${error}</div>
</form>
</body>
</html>
