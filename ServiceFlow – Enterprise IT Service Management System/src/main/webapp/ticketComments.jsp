
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.serviceflow.modal.TicketComment"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Ticket Comments - ServiceFlow</title>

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

.comment-box {
	background-color: white;
	border-radius: 8px;
	padding: 18px;
	margin-bottom: 15px;
	border-left: 4px solid #0d6efd;
}

.comment-message {
	white-space: pre-wrap;
	overflow-wrap: anywhere;
}

.comment-meta {
	color: #777;
	font-size: 13px;
}
</style>
</head>

<body>

	<%
    Integer ticketId = (Integer) request.getAttribute("ticketId");

    List<TicketComment> commentsList =
        (List<TicketComment>) request.getAttribute("commentsList");

    if (commentsList == null) {
        commentsList = new ArrayList<>();
    }

    String error = request.getParameter("error");
%>

	<!-- Sidebar -->
	<div class="sidebar">

		<h4>ServiceFlow</h4>

		<a href="dashboard">Dashboard</a> <a href="users">Manage Users</a> <a
			href="tickets">Manage Tickets</a>

	</div>

	<!-- Main Content -->
	<div class="main-content">

		<div class="d-flex justify-content-between align-items-center mb-4">

			<div>
				<h2>Ticket Comments</h2>

				<p class="text-muted">
					View and add comments for Ticket #<%= ticketId %>
				</p>
			</div>

			<a href="tickets" class="btn btn-secondary"> Back to Tickets </a>

		</div>

		<% if ("commentFailed".equals(error)) { %>

		<div class="alert alert-danger">Unable to add your comment.
			Please try again.</div>

		<% } %>

		<!-- Existing Comments -->
		<div class="card shadow-sm mb-4">

			<div class="card-header bg-white">
				<h5 class="mb-0">Conversation</h5>
			</div>

			<div class="card-body">

				<% if (commentsList.isEmpty()) { %>

				<div class="text-center text-muted py-4">
					<h6>No comments yet</h6>
					<p>Be the first to add a comment.</p>
				</div>

				<% } else { %>

				<% for (TicketComment comment : commentsList) { %>

				<div class="comment-box">

					<div class="d-flex justify-content-between mb-2">

						<strong> <%= comment.getUserName() %>
						</strong> <span class="comment-meta"> <%= comment.getCreatedAt() %>
						</span>

					</div>

					<div class="comment-message">
						<%= comment.getComment() %>
					</div>

				</div>

				<% } %>

				<% } %>

			</div>
		</div>

		<!-- Add Comment Form -->
		<div class="card shadow-sm">

			<div class="card-header bg-white">
				<h5 class="mb-0">Add a Comment</h5>
			</div>

			<div class="card-body">

				<form action="addComment" method="post">

					<input type="hidden" name="ticketId" value="<%= ticketId %>">

					<div class="mb-3">

						<label class="form-label"> Your Comment </label>

						<textarea name="comment" class="form-control" rows="4"
							placeholder="Write your comment here..." required></textarea>

					</div>

					<button type="submit" class="btn btn-primary">Submit
						Comment</button>

					<a href="tickets" class="btn btn-secondary"> Cancel </a>

				</form>

			</div>
		</div>

	</div>

</body>
</html>
