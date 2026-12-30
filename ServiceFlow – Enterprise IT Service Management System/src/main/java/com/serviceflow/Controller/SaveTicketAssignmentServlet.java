
package com.serviceflow.Controller;

import java.io.IOException;

import com.serviceflow.dao.TicketAssignmentDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/saveTicketAssignment")
public class SaveTicketAssignmentServlet extends HttpServlet {

    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        // Step 1: Read form values
        String ticketIdValue = request.getParameter("ticketId");
        String agentIdValue = request.getParameter("agentId");

        int ticketId;
        int agentId;

        // Step 2: Validate input
        try {

            ticketId = Integer.parseInt(ticketIdValue);
            agentId = Integer.parseInt(agentIdValue);

        } catch (NumberFormatException e) {

            response.sendRedirect("tickets?message=invalid_input");
            return;
        }

        // Step 3: Get logged-in user session
        HttpSession session = request.getSession(false);

        if (session == null
                || session.getAttribute("userId") == null
                || session.getAttribute("roleId") == null) {

            response.sendRedirect("login.jsp");
            return;
        }

        // Step 4: Get logged-in user details
        int assignedBy = (Integer) session.getAttribute("userId");

        int roleId = (Integer) session.getAttribute("roleId");

        Integer teamIdValue = (Integer) session.getAttribute("teamId");

        int teamId = (teamIdValue == null) ? 0 : teamIdValue;

        // Step 5: Call DAO
        TicketAssignmentDAO dao = new TicketAssignmentDAO();

        String status = dao.assignTicket(
                ticketId,
                agentId,
                assignedBy,
                roleId,
                teamId
        );

        // Step 6: Handle result
        if ("success".equals(status)) {

            response.sendRedirect(
                    "tickets?message=assigned"
            );

        } else if ("invalid_ticket".equals(status)) {

            response.sendRedirect(
                    "tickets?message=invalid_ticket"
            );

        } else if ("invalid_agent".equals(status)) {

            response.sendRedirect(
                    "tickets?message=invalid_agent"
            );

        } else if ("unauthorized".equals(status)) {

            response.sendRedirect(
                    "tickets?message=access_denied"
            );

        } else {

            response.sendRedirect(
                    "tickets?message=assignment_failed"
            );
        }
    }
}
