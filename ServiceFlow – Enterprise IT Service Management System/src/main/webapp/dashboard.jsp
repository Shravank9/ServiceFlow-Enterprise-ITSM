
<%@ page contentType="text/html;charset=UTF-8" language="java"%>

<!DOCTYPE html>
<html>

<head>

<title>ServiceFlow - Admin Dashboard</title>

<meta name="viewport" content="width=device-width, initial-scale=1">

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	rel="stylesheet">

<style>
body {
	background-color: #f4f6f9;
}

.sidebar {
	min-height: 100vh;
	background-color: #172337;
	padding: 25px 15px;
}

.sidebar h4 {
	color: white;
	margin-bottom: 35px;
}

.sidebar a {
	display: block;
	color: #cbd5e1;
	text-decoration: none;
	padding: 12px;
	border-radius: 6px;
	margin-bottom: 8px;
}

.sidebar a:hover, .sidebar a.active {
	background-color: #304766;
	color: white;
}

.main-content {
	padding: 30px;
}

.stat-card {
	border: none;
	border-radius: 12px;
	box-shadow: 0 3px 12px rgba(0, 0, 0, 0.06);
}

.stat-number {
	font-size: 30px;
	font-weight: bold;
}

.stat-label {
	color: #64748b;
}
</style>

</head>

<body>

	<%
    // GET LOGGED-IN USER NAME FROM SESSION

    String fullName = (String) session.getAttribute("fullName");

    // CHECK SESSION

    if (fullName == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>

	<div class="container-fluid">

		<div class="row">

			<!-- SIDEBAR -->

			<div class="col-md-2 sidebar">

				<h4>ServiceFlow</h4>

				<a href="dashboard" class="active"> Dashboard </a> <a href="users">
					Manage Users </a> <a href="tickets"> Manage Tickets </a> <a href="#">
					Manage Teams </a> <a href="#"> Manage Categories </a>

				<hr class="text-secondary">

				<!-- LOGOUT -->

				<a href="logout" class="text-danger"> Logout </a>

			</div>


			<!-- MAIN CONTENT -->

			<div class="col-md-10 main-content">

				<!-- PAGE HEADING -->

				<h2>Admin Dashboard</h2>

				<p class="text-muted">
					Welcome,
					<%= fullName %>! Welcome to ServiceFlow Administration Panel.
				</p>

				<hr>


				<!-- USER STATISTICS -->

				<h5 class="mb-3">User Statistics</h5>

				<div class="row g-4">

					<!-- TOTAL USERS -->

					<div class="col-md-4">

						<div class="card stat-card">

							<div class="card-body">

								<p class="stat-label">Total Users</p>

								<div class="stat-number text-primary">${totalUsers}</div>

							</div>

						</div>

					</div>


					<!-- ACTIVE USERS -->

					<div class="col-md-4">

						<div class="card stat-card">

							<div class="card-body">

								<p class="stat-label">Active Users</p>

								<div class="stat-number text-success">${activeUsers}</div>

							</div>

						</div>

					</div>


					<!-- INACTIVE USERS -->

					<div class="col-md-4">

						<div class="card stat-card">

							<div class="card-body">

								<p class="stat-label">Inactive Users</p>

								<div class="stat-number text-danger">${inactiveUsers}</div>

							</div>

						</div>

					</div>

				</div>


				<!-- TICKET STATISTICS -->

				<h5 class="mt-5 mb-3">Ticket Statistics</h5>

				<div class="row g-4">

					<!-- TOTAL TICKETS -->

					<div class="col-md-4">

						<div class="card stat-card">

							<div class="card-body">

								<p class="stat-label">Total Tickets</p>

								<div class="stat-number text-primary">${totalTickets}</div>

							</div>

						</div>

					</div>


					<!-- NEW TICKETS -->

					<div class="col-md-4">

						<div class="card stat-card">

							<div class="card-body">

								<p class="stat-label">New Tickets</p>

								<div class="stat-number text-warning">${newTickets}</div>

							</div>

						</div>

					</div>


					<!-- RESOLVED TICKETS -->

					<div class="col-md-4">

						<div class="card stat-card">

							<div class="card-body">

								<p class="stat-label">Resolved Tickets</p>

								<div class="stat-number text-success">${resolvedTickets}</div>

							</div>

						</div>

					</div>

				</div>

			</div>

		</div>

	</div>

</body>

</html>
