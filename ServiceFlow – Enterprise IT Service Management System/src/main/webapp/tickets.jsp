
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="com.serviceflow.modal.Ticket" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Manage Tickets - ServiceFlow</title>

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

.sidebar a:hover,
.sidebar a.active {
    background-color: #34445f;
    color: white;
}

.main-content {
    padding: 30px;
}

.table-container {
    background: white;
    padding: 25px;
    border-radius: 10px;
    box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
}

.table th {
    background-color: #eef2f7;
    white-space: nowrap;
}

.table td {
    vertical-align: middle;
    white-space: nowrap;
}

.action-buttons {
    display: flex;
    gap: 5px;
    flex-wrap: wrap;
}
</style>

</head>

<body>

<%
    List<Ticket> tickets =
        (List<Ticket>) request.getAttribute("ticketsList");

    int totalTickets = (tickets != null) ? tickets.size() : 0;
%>

<div class="container-fluid">
    <div class="row">

        <!-- SIDEBAR -->
        <div class="col-md-2 sidebar">

            <h4>ServiceFlow</h4>

            <a href="dashboard">Dashboard</a>

            <a href="users">Manage Users</a>

            <a href="tickets" class="active">Manage Tickets</a>

        </div>


        <!-- MAIN CONTENT -->
        <div class="col-md-10 main-content">

            <!-- PAGE HEADER -->
            <div class="d-flex justify-content-between align-items-center mb-4">

                <div>
                    <h2>Manage Tickets</h2>
                    <p class="text-muted">
                        View and monitor all IT support tickets.
                    </p>
                </div>

                <a href="dashboard" class="btn btn-outline-secondary">
                    Back to Dashboard
                </a>

            </div>


            <!-- TICKET TABLE -->
            <div class="table-container">

                <div class="d-flex justify-content-between mb-3">

                    <h5>All Tickets</h5>

                    <span class="badge bg-primary">
                        Total Tickets: <%= totalTickets %>
                    </span>

                </div>


                <div class="table-responsive">

                    <table class="table table-hover table-bordered">

                        <thead>
                            <tr>
                                <th>Ticket ID</th>
                                <th>Title</th>
                                <th>Employee</th>
                                <th>Category</th>
                                <th>Priority</th>
                                <th>Assigned Agent</th>
                                <th>Status</th>
                                <th>Created At</th>
                                <th>Action</th>
                            </tr>
                        </thead>


                        <tbody>

                        <%
                            if (tickets != null && !tickets.isEmpty()) {

                                for (Ticket ticket : tickets) {
                        %>

                            <tr>

                                <!-- TICKET ID -->
                                <td>
                                    <%= ticket.getTicketId() %>
                                </td>


                                <!-- TITLE -->
                                <td>
                                    <%= ticket.getTitle() %>
                                </td>


                                <!-- EMPLOYEE -->
                                <td>
                                    <%= ticket.getEmployeeName() %>
                                </td>


                                <!-- CATEGORY -->
                                <td>
                                    <%= ticket.getCategoryName() != null
                                        ? ticket.getCategoryName()
                                        : "Not Assigned" %>
                                </td>


                                <!-- PRIORITY -->
                                <td>
                                    <span class="badge bg-warning text-dark">
                                        <%= ticket.getPriority() %>
                                    </span>
                                </td>


                                <!-- ASSIGNED AGENT -->
                                <td>
                                    <%= ticket.getAssignedAgent() != null
                                        ? ticket.getAssignedAgent()
                                        : "Not Assigned" %>
                                </td>


                                <!-- STATUS -->
                                <td>
                                    <span class="badge bg-info text-dark">
                                        <%= ticket.getStatus() %>
                                    </span>
                                </td>


                                <!-- CREATED DATE -->
                                <td>
                                    <%= ticket.getCreatedAt() %>
                                </td>


                                <!-- ACTION -->
                                <td>

                                    <div class="action-buttons">

                                        <!-- VIEW -->
                                        <a href="ticketDetails?ticketId=<%= ticket.getTicketId() %>"
                                           class="btn btn-primary btn-sm">
                                            View
                                        </a>


                                        <!-- COMMENTS -->
                                        <a href="ticketComments?ticketId=<%= ticket.getTicketId() %>"
                                           class="btn btn-info btn-sm">
                                            Comments
                                        </a>


                                        <!-- HISTORY -->
                                        <a href="ticketHistory?ticketId=<%= ticket.getTicketId() %>"
                                           class="btn btn-dark btn-sm">
                                            History
                                        </a>


                                        <!-- ASSIGN / REASSIGN -->
                                        <a href="assignTicket?ticketId=<%= ticket.getTicketId() %>"
                                           class="btn <%= ticket.getAssignedAgent() == null
                                               ? "btn-success" : "btn-warning" %> btn-sm">

                                            <%= ticket.getAssignedAgent() == null
                                                ? "Assign" : "Reassign" %>

                                        </a>

                                    </div>

                                </td>

                            </tr>

                        <%
                                }

                            } else {
                        %>

                            <tr>
                                <td colspan="9"
                                    class="text-center text-muted py-4">

                                    No tickets found.

                                </td>
                            </tr>

                        <%
                            }
                        %>

                        </tbody>

                    </table>

                </div>

            </div>

        </div>

    </div>
</div>

</body>
</html>
