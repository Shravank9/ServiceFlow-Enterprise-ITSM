
package com.serviceflow.Controller;

import java.io.IOException;
import java.util.List;

import com.serviceflow.dao.TicketAccessDAO;
import com.serviceflow.dao.UserDAO;
import com.serviceflow.modal.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/assignTicket")
public class AssignTicketServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		// STEP 1: Check login session
		HttpSession session = request.getSession(false);

		if (session == null || session.getAttribute("userId") == null || session.getAttribute("roleId") == null) {

			response.sendRedirect("login.jsp");
			return;
		}

		// STEP 2: Get logged-in user details
		int userId = (Integer) session.getAttribute("userId");
		int roleId = (Integer) session.getAttribute("roleId");

		Integer teamIdValue = (Integer) session.getAttribute("teamId");
		int teamId = (teamIdValue == null) ? 0 : teamIdValue;

		// STEP 3: Allow only Admin and Team Lead
		if (roleId != 3 && roleId != 4) {

			response.sendRedirect("tickets?message=access_denied");
			return;
		}

		// STEP 4: Read and validate ticket ID
		String ticketIdParam = request.getParameter("ticketId");

		int ticketId;

		try {

			if (ticketIdParam == null || ticketIdParam.trim().isEmpty()) {
				throw new NumberFormatException();
			}

			ticketId = Integer.parseInt(ticketIdParam);

			if (ticketId <= 0) {
				throw new NumberFormatException();
			}

		} catch (NumberFormatException e) {

			response.sendRedirect("tickets?message=invalid_ticket");
			return;
		}

		// STEP 5: Check ticket access
		TicketAccessDAO accessDAO = new TicketAccessDAO();

		boolean hasAccess = accessDAO.canAccessTicket(ticketId, userId, roleId, teamId);

		if (!hasAccess) {

			response.sendRedirect("tickets?message=access_denied");
			return;
		}

		// STEP 6: Load active Support Agents
		UserDAO userDAO = new UserDAO();

		List<User> agentsList;

		if (roleId == 4) {

			// Admin can see all active Support Agents
			agentsList = userDAO.getSupportAgents();

		} else {

			// Team Lead can see agents in their own team
			if (teamId <= 0) {
				response.sendRedirect("tickets?message=invalid_team");
				return;
			}

			agentsList = userDAO.getSupportAgents(teamId);
		}

		// STEP 7: Send information to JSP
		request.setAttribute("agentsList", agentsList);
		request.setAttribute("ticketId", ticketId);

		// STEP 8: Open assignment page
		request.getRequestDispatcher("assignTicket.jsp").forward(request, response);
	}
}
