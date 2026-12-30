
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login - ServiceFlow</title>

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	rel="stylesheet">

<style>
body {
	background-color: #f4f6f9;
	min-height: 100vh;
	display: flex;
	justify-content: center;
	align-items: center;
}

.login-card {
	background: white;
	width: 100%;
	max-width: 420px;
	padding: 35px;
	border-radius: 12px;
	box-shadow: 0 4px 15px rgba(0, 0, 0, 0.08);
}

.login-title {
	font-weight: 700;
	color: #172033;
}

.login-subtitle {
	color: #64748b;
	font-size: 14px;
}

.form-label {
	font-weight: 500;
}

.btn-login {
	background-color: #172033;
	color: white;
	width: 100%;
	padding: 11px;
}

.btn-login:hover {
	background-color: #34445f;
	color: white;
}
</style>

</head>

<body>

	<%
    String message = (String) request.getAttribute("message");
%>

	<div class="container">

		<div class="login-card mx-auto">

			<!-- HEADER -->
			<div class="text-center mb-4">

				<h2 class="login-title">ServiceFlow</h2>

				<p class="login-subtitle">Enterprise IT Service Management</p>

			</div>

			<!-- ERROR MESSAGE -->
			<% if (message != null) { %>

			<div class="alert alert-danger">
				<%= message %>
			</div>

			<% } %>

			<!-- LOGIN FORM -->
			<form action="login" method="post">

				<div class="mb-3">

					<label class="form-label">Email Address</label> <input type="email"
						name="email" class="form-control" placeholder="Enter your email"
						required>

				</div>

				<div class="mb-4">

					<label class="form-label">Password</label> <input type="password"
						name="password" class="form-control"
						placeholder="Enter your password" required>

				</div>

				<button type="submit" class="btn btn-login">Login</button>

			</form>

			<div class="text-center mt-4">

				<small class="text-muted"> ServiceFlow IT Support Portal </small>

			</div>

		</div>

	</div>

</body>
</html>
