<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>ServiceFlow - Add User</title>

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	rel="stylesheet">

<%
    String message = (String) request.getAttribute("message");

    if (message != null) {
%>
<div class="alert alert-danger">
	<%= message %>
</div>
<%
    }
%>
</head>

<body>

	<div class="container mt-5">

		<h2 class="mb-4">Add New User</h2>

		<form action="addUser" method="post">

			<div class="mb-3">
				<label class="form-label">Full Name</label> <input type="text"
					name="fullName" class="form-control" required>
			</div>

			<div class="mb-3">
				<label class="form-label">Email</label> <input type="email"
					name="email" class="form-control" required>
			</div>

			<div class="mb-3">
				<label class="form-label">Password</label> <input type="password"
					name="password" class="form-control" required>
			</div>

			<div class="mb-3">
				<label class="form-label">Role ID</label> <select name="roleId"
					class="form-select" required>
					<option value="">Select Role</option>
					<option value="1">Employee</option>
					<option value="2">Support Agent</option>
					<option value="3">Team Lead</option>
					<option value="4">Admin</option>
				</select>
			</div>

			<button type="submit" class="btn btn-primary">Add User</button>

			<a href="users" class="btn btn-secondary"> Back </a>

		</form>

	</div>

</body>
</html>