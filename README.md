# ServiceFlow – Enterprise IT Service Management System

<p align="center">
  <strong>A Java-Based Enterprise IT Support and Ticket Management Application</strong>
</p>

<p align="center">
  Java · Servlets · JSP · JDBC · MySQL · Bootstrap
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-17-orange?logo=openjdk" />
  <img src="https://img.shields.io/badge/JSP-Java%20Web-blue" />
  <img src="https://img.shields.io/badge/Servlets-Jakarta-red" />
  <img src="https://img.shields.io/badge/MySQL-Database-blue?logo=mysql" />
  <img src="https://img.shields.io/badge/Bootstrap-5-purple?logo=bootstrap" />
  <img src="https://img.shields.io/badge/Server-Tomcat%2011-yellow?logo=apachetomcat" />
</p>

---

## About the Project

**ServiceFlow** is an Enterprise IT Service Management System designed to manage IT support requests, track technical issues, and streamline communication between employees and IT support teams.

The application provides a centralized platform where employees can raise support tickets, support agents can handle assigned issues, team leads can manage ticket assignments, and administrators can manage users and monitor tickets.

The project is developed using Java Servlets, JSP, JDBC, and MySQL, following a layered architecture to separate presentation, business logic, and database operations.

## Application Screenshots

### Login Page

![ServiceFlow Login](screenshots/login.png)

### Dashboard

![ServiceFlow Dashboard](screenshots/dashboard.png)

### User Management

![Manage Users](screenshots/users.png)

### Add User

![Add User](screenshots/add-user.png)

### Edit User

![Edit User](screenshots/edit-user.png)

### Ticket Management

![Manage Tickets](screenshots/tickets.png)

### Ticket Details

![Ticket Details](screenshots/ticket-details.png)

### Assign and Reassign Tickets

![Assign Ticket](screenshots/assign-ticket.png)

### Ticket Comments

![Ticket Comments](screenshots/ticket-comments.png)

### Ticket History

![Ticket History](screenshots/ticket-history.png)

> Add your actual application screenshots to the `screenshots` folder using the filenames shown above.

---

## Features

### User Management
- Create and manage user accounts
- Role-based user access
- Assign users to support teams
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
- Track ticket progress
- Support waiting-for-employee status
- Resolve and close tickets
- Reopen previously resolved or closed tickets
- Maintain ticket status change history

### Ticket Collaboration
- Add comments to tickets
- View ticket conversations
- Track ticket updates
- Maintain ticket activity records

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

---

## User Roles

| Role | Responsibilities |
|---|---|
| Employee | Create support tickets, view personal tickets, and add comments |
| Support Agent | Handle assigned tickets, update ticket status, and communicate through comments |
| Team Lead | Monitor team tickets, assign and reassign support agents, and manage ticket workflows |
| Admin | Manage users, monitor tickets, and perform administrative operations |

---

## Ticket Lifecycle

ServiceFlow supports controlled ticket status transitions.

```text
NEW
 |
 v
ASSIGNED
 |
 v
IN_PROGRESS
 |
 +--------------------------+
 |                          |
 v                          v
WAITING_FOR_EMPLOYEE      RESOLVED
 |                          |
 v                          v
IN_PROGRESS                CLOSED
 |                          |
 v                          v
RESOLVED                   REOPENED
 |                          |
 v                          v
CLOSED                     IN_PROGRESS
```

The application validates status transitions to prevent invalid workflow changes.

---

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 17 | Backend application development |
| Java Servlets | Request handling and controller logic |
| JSP | Dynamic web pages |
| JDBC | Database connectivity |
| MySQL | Relational database |
| HTML5 | Page structure |
| CSS3 | Styling |
| Bootstrap 5 | Responsive user interface |
| BCrypt | Password hashing |
| Apache Tomcat 11 | Web application server |
| Eclipse IDE | Development environment |
| Git | Version control |
| GitHub | Source code hosting |

---

## Application Architecture

ServiceFlow follows a layered architecture.

```text
                 User Browser
                      |
                      v
              JSP Presentation
                      |
                      v
             Servlet Controllers
                      |
                      v
                  DAO Layer
                      |
                      v
                    JDBC
                      |
                      v
               MySQL Database
```

### Architecture Components

**JSP Presentation Layer**

Displays application pages, forms, tables, dashboards, and ticket information.

**Servlet Controller Layer**

Handles HTTP requests, session validation, request processing, and application navigation.

**DAO Layer**

Encapsulates database operations and separates SQL logic from controller code.

**JDBC Layer**

Provides connectivity between the Java application and MySQL database.

**Database Layer**

Stores users, roles, teams, tickets, assignments, comments, and history.

---

## Project Structure

```text
ServiceFlow-Enterprise-ITSM/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/serviceflow/
│       │       ├── Controller/
│       │       ├── dao/
│       │       ├── modal/
│       │       ├── util/
│       │       └── test/
│       │
│       └── webapp/
│           ├── WEB-INF/
│           │   ├── lib/
│           │   └── web.xml
│           │
│           ├── login.jsp
│           ├── dashboard.jsp
│           ├── users.jsp
│           ├── addUser.jsp
│           ├── editUser.jsp
│           ├── tickets.jsp
│           ├── ticketDetails.jsp
│           ├── assignTicket.jsp
│           ├── ticketComments.jsp
│           └── ticketHistory.jsp
│
├── screenshots/
│   ├── login.png
│   ├── dashboard.png
│   ├── users.png
│   ├── add-user.png
│   ├── edit-user.png
│   ├── tickets.png
│   ├── ticket-details.png
│   ├── assign-ticket.png
│   ├── ticket-comments.png
│   └── ticket-history.png
│
├── .classpath
├── .project
├── LICENSE
└── README.md
```

---

## Database Design

The application uses a relational MySQL database named:

`serviceflow_db`

### Main Database Tables

| Table | Purpose |
|---|---|
| users | Stores user accounts and team assignments |
| roles | Stores application role definitions |
| teams | Stores support team information |
| categories | Stores ticket categories |
| sla_rules | Stores SLA rule configuration |
| tickets | Stores IT support ticket information |
| ticket_assignments | Tracks ticket assignments and reassignments |
| ticket_comments | Stores ticket conversations |
| ticket_history | Tracks ticket status changes and activities |

---

## Installation and Setup

### Prerequisites

Install the following software:

- Java JDK 17
- Eclipse IDE
- Apache Tomcat 11
- MySQL Server
- MySQL Connector/J

### 1. Clone the Repository

```bash
git clone https://github.com/Shravank9/ServiceFlow-Enterprise-ITSM.git
```

### 2. Import into Eclipse

1. Open Eclipse IDE.
2. Select File → Import.
3. Choose Existing Projects into Workspace.
4. Select the cloned ServiceFlow project directory.
5. Finish the import.

### 3. Configure MySQL Database

Create the database:

```sql
CREATE DATABASE serviceflow_db;
```

Import or execute the database schema and required initial data.

### 4. Configure Database Connection

Open:

`com.serviceflow.util.DBConnection`

Configure your local MySQL connection details:

- Database URL
- MySQL username
- MySQL password

Do not commit personal database credentials to GitHub.

### 5. Configure Apache Tomcat

1. Add Apache Tomcat 11 to Eclipse.
2. Configure the project to use Tomcat.
3. Verify the Jakarta Servlet API configuration.
4. Ensure MySQL Connector/J and BCrypt dependencies are available.
5. Add the project to the Tomcat server.

### 6. Run the Application

Start the Tomcat server from Eclipse.

Open the application in your browser:

```text
http://localhost:8081/ServiceFlow_Enterprise_IT_Service_Management_System/
```

The port and context path may differ depending on your local server configuration.

---

## Security Features

- BCrypt-based password hashing and verification
- Session-based authentication
- Role-based authorization
- Ticket-level access checks
- PreparedStatement-based database operations
- Controlled ticket status transitions
- Transaction-based ticket assignment and status updates

---

## Learning Outcomes

This project demonstrates practical implementation of:

- Java web application development
- Servlet and JSP integration
- JDBC and MySQL database operations
- DAO design pattern
- Session management
- Role-based access control
- CRUD operations
- Database transactions
- Ticket assignment and reassignment logic
- Application-level validation
- Enterprise-style workflow management

---

## Future Enhancements

- Email notifications for ticket updates
- SLA deadline monitoring and automatic escalation
- Advanced ticket search and filtering
- Pagination for large ticket lists
- Reporting and analytics
- REST API development
- Migration to Spring Boot
- Automated testing

---

## Repository

GitHub:

[ServiceFlow – Enterprise ITSM](https://github.com/Shravank9/ServiceFlow-Enterprise-ITSM)

---

## Application Screenshots

### Login Page
![ServiceFlow Login](ServiceFlow%20%E2%80%93%20Enterprise%20IT%20Service%20Management%20System/Screenshots/serviceflow-login.png.png)

### Admin Dashboard
![Admin Dashboard](ServiceFlow%20%E2%80%93%20Enterprise%20IT%20Service%20Management%20System/Screenshots/admin-dashboard.png.png)

### Add New User
![Add New User](ServiceFlow%20%E2%80%93%20Enterprise%20IT%20Service%20Management%20System/Screenshots/add-new-user-form.png.png)

### User Management
![User Management](ServiceFlow%20%E2%80%93%20Enterprise%20IT%20Service%20Management%20System/Screenshots/user-management-list.png.png)

### Manage Tickets - Actions View
![Manage Tickets Actions](ServiceFlow%20%E2%80%93%20Enterprise%20IT%20Service%20Management%20System/Screenshots/manage-tickets-actions-view.png.png)

### Manage Tickets - Sidebar View
![Manage Tickets Sidebar](ServiceFlow%20%E2%80%93%20Enterprise%20IT%20Service%20Management%20System/Screenshots/manage-tickets-sidebar-view.png.png)
## Author

Developed as a Java Full Stack Development project to demonstrate enterprise-style IT support ticket management using Java web technologies.

