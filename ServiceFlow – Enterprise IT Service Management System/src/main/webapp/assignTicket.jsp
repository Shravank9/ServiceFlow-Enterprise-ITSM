
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="com.serviceflow.modal.User"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Assign Ticket - ServiceFlow</title>

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	rel="stylesheet">

<style>
body {
	background-color: #f4f6f9;
}

.sidebar {
	min-height: 100vh;
	background-color: #172033;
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
	background-color: #34445f;
	color: white;
}

.main-content {
	padding: 30px;
}

.assignment-card {
	background: white;
	padding: 30px;
	border-radius: 10px;
	box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
	max-width: 650px;
}
</style>
</head>

<body>

	<%
    List<User> agents =
        (List<User>) request.getAttribute("agentsList");

    Integer ticketId =
        (Integer) request.getAttribute("ticketId");
%>

	<div class="container-fluid">

		<div class="row">

			<!-- SIDEBAR -->

			<div class="col-md-2 sidebar">

				<h4>ServiceFlow</h4>

				<a href="dashboard">Dashboard</a> <a href="users">Manage Users</a> <a
					href="tickets" class="active">Manage Tickets</a>

			</div>


			<!-- MAIN CONTENT -->

			<div class="col-md-10 main-content">

				<h2>Assign Ticket</h2>

				<p class="text-muted">Select a Support Agent to handle this
					ticket.</p>

				<div class="assignment-card mt-4">

					<h5 class="mb-4">Ticket Assignment</h5>

					<form action="saveTicketAssignment" method="post">

						<!-- TICKET ID -->

						<input type="hidden" name="ticketId" value="<%= ticketId %>">

						<div class="mb-4">

							<label class="form-label"> Ticket ID </label> <input type="text"
								class="form-control" value="<%= ticketId %>" readonly>

						</div>


						<!-- SUPPORT AGENT -->

						<div class="mb-4">

							<label class="form-label"> Select Support Agent </label> <select
								name="agentId" class="form-select" required>

								<option value="">-- Select Support Agent --</option>

								<%
                                if (agents != null && !agents.isEmpty()) {

                                    for (User agent : agents) {
                            %>

								<option value="<%= agent.getUserId() %>">
									<%= agent.getFullName() %>
								</option>

								<%
                                    }

                                }
                            %>

							</select>

							<%
                            if (agents == null || agents.isEmpty()) {
                        %>

							<small class="text-danger"> No active Support Agents
								available. </small>

							<%
                            }
                        %>

						</div>


						<!-- BUTTONS -->

						<button type="submit" class="btn btn-primary"
							<%= (agents == null || agents.isEmpty())
                                ? "disabled" : "" %>>

							Assign Ticket</button>

						<a href="tickets" class="btn btn-secondary ms-2"> Cancel </a>

					</form>

				</div>

			</div>

		</div>

	</div>

</body>
</html>
