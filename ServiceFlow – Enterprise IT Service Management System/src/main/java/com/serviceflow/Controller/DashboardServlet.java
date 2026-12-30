
package com.serviceflow.Controller;

import java.io.IOException;

import com.serviceflow.dao.DashboardDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        DashboardDAO dao = new DashboardDAO();

        int totalUsers = dao.getTotalUsers();
        int activeUsers = dao.getActiveUsers();
        int inactiveUsers = dao.getInactiveUsers();

        int totalTickets = dao.getTotalTickets();
        int newTickets = dao.getNewTickets();
        int resolvedTickets = dao.getResolvedTickets();

        request.setAttribute("totalUsers", totalUsers);
        request.setAttribute("activeUsers", activeUsers);
        request.setAttribute("inactiveUsers", inactiveUsers);

        request.setAttribute("totalTickets", totalTickets);
        request.setAttribute("newTickets", newTickets);
        request.setAttribute("resolvedTickets", resolvedTickets);

        request.getRequestDispatcher("dashboard.jsp")
               .forward(request, response);
    }
}
