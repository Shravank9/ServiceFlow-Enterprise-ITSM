
<%@ page import="com.serviceflow.modal.User" %>

<%
    User user = (User) request.getAttribute("user");

    if (user == null) {
        response.sendRedirect("users");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <title>Edit User - ServiceFlow</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">
</head>

<body class="bg-light">

<div class="container mt-5">

    <div class="card shadow">

        <div class="card-header bg-warning">
            <h4 class="mb-0">Edit User</h4>
        </div>

        <div class="card-body">

            <form action="updateUser" method="post">

                <input type="hidden" name="userId"
                       value="<%= user.getUserId() %>">

                <div class="mb-3">
                    <label class="form-label">Full Name</label>

                    <input type="text"
                           name="fullName"
                           class="form-control"
                           value="<%= user.getFullName() %>"
                           required>
                </div>

                <div class="mb-3">
                    <label class="form-label">Email</label>

                    <input type="email"
                           name="email"
                           class="form-control"
                           value="<%= user.getEmail() %>"
                           required>
                </div>

                <div class="mb-3">
                    <label class="form-label">Role</label>

                    <select name="roleId" class="form-select" required>

                        <option value="1"
                            <%= user.getRoleId() == 1 ? "selected" : "" %>>
                            Employee
                        </option>

                        <option value="2"
                            <%= user.getRoleId() == 2 ? "selected" : "" %>>
                            Support Agent
                        </option>

                        <option value="3"
                            <%= user.getRoleId() == 3 ? "selected" : "" %>>
                            Team Lead
                        </option>

                        <option value="4"
                            <%= user.getRoleId() == 4 ? "selected" : "" %>>
                            Admin
                        </option>

                    </select>
                </div>

                <button type="submit" class="btn btn-warning">
                    Update User
                </button>

                <a href="users" class="btn btn-secondary">
                    Cancel
                </a>

            </form>

        </div>
    </div>

</div>

</body>
</html>
