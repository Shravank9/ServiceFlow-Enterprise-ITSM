
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.serviceflow.modal.TicketHistory"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Ticket History - ServiceFlow</title>

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	rel="stylesheet">

<style>
body {
	background-color: #f4f6f9;
	margin: 0;
	font-family: Arial, sans-serif;
}

.sidebar {
	width: 240px;
	height: 100vh;
	position: fixed;
	background-color: #212529;
	padding: 25px 15px;
	color: white;
}

.sidebar h4 {
	margin-bottom: 35px;
	text-align: center;
}

.sidebar a {
	display: block;
	color: #ddd;
	text-decoration: none;
	padding: 12px 15px;
	margin-bottom: 8px;
	border-radius: 5px;
}

.sidebar a:hover {
	background-color: #343a40;
	color: white;
}

.main-content {
	margin-left: 240px;
	padding: 30px;
}

.history-card {
	background-color: white;
	border-radius: 8px;
	padding: 20px;
	margin-bottom: 18px;
	border-left: 4px solid #0d6efd;
	box-shadow: 0 2px 5px rgba(0, 0, 0, 0.05);
}

.history-meta {
	color: #777;
	font-size: 13px;
}

.status-badge {
	padding: 6px 12px;
	border-radius: 20px;
	font-size: 12px;
	font-weight: bold;
	background-color: #e7f1ff;
	color: #0d6efd;
}

.arrow {
	color: #777;
	margin: 0 8px;
}
</style>
</head>

<body>

	<%
    Integer ticketId = (Integer) request.getAttribute("ticketId");

    List<TicketHistory> historyList =
        (List<TicketHistory>) request.getAttribute("historyList");

    if (historyList == null) {
        historyList = new ArrayList<>();
    }
%>

	<!-- Sidebar -->
	<div class="sidebar">

		<h4>ServiceFlow</h4>

		<a href="dashboard">Dashboard</a> <a href="users">Manage Users</a> <a
			href="tickets">Manage Tickets</a>

	</div>


	<!-- Main Content -->
	<div class="main-content">

		<!-- Page Header -->
		<div class="d-flex justify-content-between align-items-center mb-4">

			<div>
				<h2>Ticket History</h2>

				<p class="text-muted">
					Activity timeline for Ticket #<%= ticketId %>
				</p>
			</div>

			<a href="tickets" class="btn btn-secondary"> Back to Tickets </a>

		</div>


		<!-- History Timeline -->
		<div class="card shadow-sm">

			<div class="card-header bg-white">

				<h5 class="mb-0">Activity Timeline</h5>

			</div>

			<div class="card-body">

				<% if (historyList.isEmpty()) { %>

				<div class="text-center text-muted py-5">

					<h6>No history available</h6>

					<p>Ticket activity will appear here.</p>

				</div>

				<% } else { %>

				<% for (TicketHistory history : historyList) { %>

				<div class="history-card">

					<div class="d-flex justify-content-between align-items-center mb-3">

						<strong> <%= history.getChangedByName() %>
						</strong> <span class="history-meta"> <%= history.getChangedAt() %>
						</span>

					</div>


					<div class="mb-3">

						<% if (history.getOldStatus() != null) { %>

						<span class="status-badge"> <%= history.getOldStatus() %>
						</span> <span class="arrow">→</span>

						<% } else { %>

						<span class="text-muted"> Initial status </span> <span
							class="arrow">→</span>

						<% } %>

						<span class="status-badge"> <%= history.getNewStatus() %>
						</span>

					</div>


					<div>

						<strong>Remarks:</strong>

						<p class="text-muted mb-0 mt-1">
							<%= history.getRemarks() == null
                                    ? "No remarks provided"
                                    : history.getRemarks() %>
						</p>

					</div>

				</div>

				<% } %>

				<% } %>

			</div>

		</div>

	</div>

</body>
</html>
