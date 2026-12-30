
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="com.serviceflow.modal.Ticket"%>

<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">

<title>Ticket Details - ServiceFlow</title>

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

.details-card {
    background: white;
    padding: 30px;
    border-radius: 10px;
    box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
}

.detail-label {
    color: #64748b;
    font-size: 14px;
    margin-bottom: 5px;
}

.detail-value {
    font-weight: 500;
    margin-bottom: 22px;
}

</style>

</head>

<body>

<%

    // GET TICKET OBJECT

    Ticket ticket = (Ticket) request.getAttribute("ticket");

    if (ticket == null) {

        response.sendRedirect("tickets");
        return;
    }

    // GET MESSAGE FROM URL

    String message = request.getParameter("message");

    // GET CURRENT TICKET STATUS

    String currentStatus = ticket.getStatus();

    if (currentStatus != null) {
        currentStatus = currentStatus.trim().toUpperCase();
    }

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


            <!-- PAGE HEADING -->

            <div class="mb-4">

                <h2>Ticket Details</h2>

                <p class="text-muted">
                    Complete information about the selected support ticket.
                </p>

            </div>


            <!-- SUCCESS AND ERROR MESSAGES -->

            <% if ("status_updated".equals(message)) { %>

                <div class="alert alert-success">
                    Ticket status updated successfully!
                </div>

            <% } else if ("same_status".equals(message)) { %>

                <div class="alert alert-warning">
                    The ticket already has this status.
                </div>

            <% } else if ("invalid_status".equals(message)) { %>

                <div class="alert alert-danger">
                    Invalid ticket status selected.
                </div>

            <% } else if ("remarks_required".equals(message)) { %>

                <div class="alert alert-warning">
                    Please enter remarks before updating the status.
                </div>

            <% } else if ("invalid_transition".equals(message)) { %>

                <div class="alert alert-danger">
                    This status transition is not allowed.
                    Please follow the ticket workflow.
                </div>

            <% } else if ("update_failed".equals(message)) { %>

                <div class="alert alert-danger">
                    Unable to update ticket status. Please try again.
                </div>

            <% } %>


            <!-- TICKET DETAILS CARD -->

            <div class="details-card">


                <!-- TICKET ID AND STATUS -->

                <div class="d-flex justify-content-between align-items-center mb-4">

                    <h4>
                        Ticket #<%= ticket.getTicketId() %>
                    </h4>

                    <span class="badge bg-info text-dark">
                        <%= ticket.getStatus() %>
                    </span>

                </div>


                <hr>


                <div class="row">


                    <!-- TICKET TITLE -->

                    <div class="col-md-6">

                        <p class="detail-label">Ticket Title</p>

                        <p class="detail-value">
                            <%= ticket.getTitle() %>
                        </p>

                    </div>


                    <!-- CATEGORY -->

                    <div class="col-md-6">

                        <p class="detail-label">Category</p>

                        <p class="detail-value">

                            <%= ticket.getCategoryName() != null
                                ? ticket.getCategoryName()
                                : "Not Assigned" %>

                        </p>

                    </div>


                    <!-- EMPLOYEE NAME -->

                    <div class="col-md-6">

                        <p class="detail-label">Employee Name</p>

                        <p class="detail-value">
                            <%= ticket.getEmployeeName() %>
                        </p>

                    </div>


                    <!-- EMPLOYEE EMAIL -->

                    <div class="col-md-6">

                        <p class="detail-label">Employee Email</p>

                        <p class="detail-value">
                            <%= ticket.getEmployeeEmail() %>
                        </p>

                    </div>


                    <!-- PRIORITY -->

                    <div class="col-md-6">

                        <p class="detail-label">Priority</p>

                        <p class="detail-value">
                            <%= ticket.getPriority() %>
                        </p>

                    </div>


                    <!-- ASSIGNED AGENT -->

                    <div class="col-md-6">

                        <p class="detail-label">Assigned Agent</p>

                        <p class="detail-value">

                            <%= ticket.getAssignedAgent() != null
                                ? ticket.getAssignedAgent()
                                : "Not Assigned" %>

                        </p>

                    </div>


                    <!-- CREATED AT -->

                    <div class="col-md-6">

                        <p class="detail-label">Created At</p>

                        <p class="detail-value">
                            <%= ticket.getCreatedAt() %>
                        </p>

                    </div>


                    <!-- LAST UPDATED -->

                    <div class="col-md-6">

                        <p class="detail-label">Last Updated</p>

                        <p class="detail-value">
                            <%= ticket.getUpdatedAt() %>
                        </p>

                    </div>


                    <!-- DESCRIPTION -->

                    <div class="col-md-12">

                        <p class="detail-label">Description</p>

                        <p class="detail-value">

                            <%= ticket.getDescription() != null
                                ? ticket.getDescription()
                                : "No description available" %>

                        </p>

                    </div>


                </div>


                <hr>


                <!-- UPDATE TICKET STATUS -->

                <h5 class="mb-3">Update Ticket Status</h5>


                <% if ("NEW".equals(currentStatus)) { %>

                    <div class="alert alert-warning">

                        This ticket is not assigned yet.
                        Please assign it to a Support Agent before
                        updating its status.

                    </div>

                <% } else if (
                    "ASSIGNED".equals(currentStatus)
                    || "IN_PROGRESS".equals(currentStatus)
                    || "WAITING_FOR_EMPLOYEE".equals(currentStatus)
                    || "RESOLVED".equals(currentStatus)
                    || "CLOSED".equals(currentStatus)
                    || "REOPENED".equals(currentStatus)
                ) { %>


                    <form action="updateTicketStatus" method="post">


                        <!-- TICKET ID -->

                        <input
                            type="hidden"
                            name="ticketId"
                            value="<%= ticket.getTicketId() %>">


                        <!-- STATUS DROPDOWN -->

                        <div class="mb-3">

                            <label class="form-label">
                                Select New Status
                            </label>

                            <select
                                name="status"
                                class="form-select"
                                required>

                                <option value="">
                                    -- Select Status --
                                </option>


                                <% if ("ASSIGNED".equals(currentStatus)) { %>

                                    <option value="IN_PROGRESS">
                                        In Progress
                                    </option>


                                <% } else if ("IN_PROGRESS".equals(currentStatus)) { %>

                                    <option value="WAITING_FOR_EMPLOYEE">
                                        Waiting for Employee
                                    </option>

                                    <option value="RESOLVED">
                                        Resolved
                                    </option>


                                <% } else if ("WAITING_FOR_EMPLOYEE".equals(currentStatus)) { %>

                                    <option value="IN_PROGRESS">
                                        In Progress
                                    </option>

                                    <option value="RESOLVED">
                                        Resolved
                                    </option>


                                <% } else if ("RESOLVED".equals(currentStatus)) { %>

                                    <option value="CLOSED">
                                        Closed
                                    </option>

                                    <option value="REOPENED">
                                        Reopened
                                    </option>


                                <% } else if ("CLOSED".equals(currentStatus)) { %>

                                    <option value="REOPENED">
                                        Reopened
                                    </option>


                                <% } else if ("REOPENED".equals(currentStatus)) { %>

                                    <option value="IN_PROGRESS">
                                        In Progress
                                    </option>

                                <% } %>


                            </select>

                        </div>


                        <!-- REMARKS -->

                        <div class="mb-3">

                            <label class="form-label">
                                Remarks
                            </label>

                            <textarea
                                name="remarks"
                                class="form-control"
                                rows="3"
                                placeholder="Enter reason for status change..."
                                required></textarea>

                        </div>


                        <!-- UPDATE BUTTON -->

                        <button
                            type="submit"
                            class="btn btn-primary">

                            Update Status

                        </button>


                    </form>


                <% } else { %>

                    <div class="alert alert-danger">
                        Unknown ticket status. Status cannot be updated.
                    </div>

                <% } %>


                <hr>


                <!-- TICKET HISTORY AND BACK BUTTON -->

                <div class="d-flex gap-2 mt-3">

                    <a
                        href="ticketHistory?id=<%= ticket.getTicketId() %>"
                        class="btn btn-dark">

                        View Ticket History

                    </a>

                    <a
                        href="tickets"
                        class="btn btn-secondary">

                        Back to Tickets

                    </a>

                </div>


            </div>


        </div>


    </div>

</div>


</body>

</html>
