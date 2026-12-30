# ServiceFlow – Enterprise IT Service Management System

<p align="center">
  <strong>A Java Web Application for IT Support Ticket Management</strong>
</p>

<p align="center">
  Java · Servlets · JSP · JDBC · MySQL · Bootstrap
</p>

---

## Overview

ServiceFlow is an Enterprise IT Service Management System developed to manage IT support requests, track issues, and organize communication between employees and IT support teams.

The application provides a centralized platform where employees can raise support tickets, support agents can handle assigned issues, team leads can manage ticket assignments, and administrators can manage users and monitor tickets.

The project is built using Java Servlets, JSP, JDBC, and MySQL, following a layered application architecture.

## Key Features

### User Management
- Create and manage user accounts
- Role-based user access
- Assign users to teams
- Edit user information
- Activate and deactivate accounts
- Secure password storage using BCrypt hashing

### Ticket Management
- View and manage IT support tickets
- Access detailed ticket information
- Assign tickets to support agents
- Reassign tickets when required
- Track ticket priority and status
- View tickets according to user permissions

### Ticket Workflow
- Manage ticket status transitions
- Track tickets throughout their lifecycle
- Support waiting-for-employee status
- Resolve and close tickets
- Reopen previously resolved or closed tickets
- Maintain a record of ticket status changes

### Ticket Collaboration
- Add comments to tickets
- View ticket conversations
- Track ticket updates
- Maintain ticket history and activity records

### Dashboard
- View total users
- Monitor active and inactive users
- View ticket statistics
- Monitor new and resolved tickets

### Authentication and Authorization
- Login and logout functionality
- Session-based authentication
- Role-based access control
- Ticket-level access validation
- BCrypt password verification

## User Roles

| Role | Responsibilities |
|---|---|
| Employee | Create support tickets, view personal tickets, and add comments |
| Support Agent | Handle assigned tickets, update ticket status, and communicate through comments |
| Team Lead | Monitor team tickets, assign and reassign agents, and manage team ticket workflows
