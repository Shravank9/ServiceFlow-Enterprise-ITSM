<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="com.serviceflow.modal.User"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>ServiceFlow - Users</title>

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	rel="stylesheet">

</head>
<body>

	<div class="container mt-5">

		<h2 class="mb-4">User Management</h2>

		<a href="addUser.jsp" class="btn btn-primary mb-3"> Add New User </a>

		<table class="table table-bordered table-striped">

			<thead class="table-dark">
				<tr>
					<th>User ID</th>
					<th>Full Name</th>
					<th>Email</th>
					<th>Role ID</th>
					<th>Team ID</th>
					<th>Status</th>
					<th colspan=4>Action</th>
				</tr>
			</thead>

			<tbody>

				<%
                List<User> users =
                    (List<User>) request.getAttribute("usersList");

                if (users != null && !users.isEmpty()) {

                    for (User user : users) {
            %>

				<tr>
					<td><%= user.getUserId() %></td>
					<td><%= user.getFullName() %></td>
					<td><%= user.getEmail() %></td>
					<td><%= user.getRoleId() %></td>
					<td><%= user.getTeamId() %></td>
					<td><%= user.getStatus() %></td>
					<td><a href="editUser?id=<%= user.getUserId() %>"
						class="btn btn-warning btn-sm"> Edit </a></td>

					<td><a href="deleteUser?id=<%= user.getUserId() %>"
						class="btn btn-danger btn-sm"
						onclick="return confirm('Are you sure you want to delete this user?');">
							Delete </a></td>


					<td>

						<form action="changeUserStatus" method="post">

							<input type="hidden" name="userId"
								value="<%= user.getUserId() %>">

							<% if ("ACTIVE".equalsIgnoreCase(user.getStatus())) { %>

							<input type="hidden" name="status" value="INACTIVE">

							<button type="submit" class="btn btn-danger btn-sm">
								Deactivate</button>

							<% } else { %>

							<input type="hidden" name="status" value="ACTIVE">

							<button type="submit" class="btn btn-success btn-sm">
								Activate</button>

							<% } %>

						</form>

					</td>

				</tr>

				<%
                    }

                } else {
            %>

				<tr>
					<td colspan="6" class="text-center">No users found.</td>
				</tr>

				<%
                }
            %>

			</tbody>

		</table>

	</div>

</body>
</html>