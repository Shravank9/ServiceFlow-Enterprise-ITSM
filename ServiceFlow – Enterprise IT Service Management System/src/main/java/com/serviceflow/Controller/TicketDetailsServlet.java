package com.serviceflow.Controller;

import java.io.IOException;

import com.serviceflow.dao.TicketAccessDAO;
import com.serviceflow.dao.TicketDAO;
import com.serviceflow.modal.Ticket;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/ticketDetails")
public class TicketDetailsServlet extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String id = request.getParameter("id");

		int ticketId;

		try {
			ticketId = Integer.parseInt(id);

		} catch (NumberFormatException e) {

			response.sendRedirect("tickets?message=invalid_ticket");
			return;
		}

		// Get logged-in user session
		HttpSession session = request.getSession(false);

		if (session == null || session.getAttribute("userId") == null || session.getAttribute("roleId") == null) {

			response.sendRedirect("login.jsp");
			return;
		}

		int userId = (Integer) session.getAttribute("userId");
		int roleId = (Integer) session.getAttribute("roleId");

		Integer teamIdValue = (Integer) session.getAttribute("teamId");

		int teamId = (teamIdValue == null) ? 0 : teamIdValue;

		// Check ticket access
		TicketAccessDAO accessDAO = new TicketAccessDAO();

		boolean allowed = accessDAO.canAccessTicket(ticketId, userId, roleId, teamId);

		if (!allowed) {

			response.sendRedirect("tickets?message=access_denied");

			return;
		}

		// Fetch ticket details
		TicketDAO dao = new TicketDAO();

		Ticket ticket = dao.getTicketById(ticketId);

		if (ticket == null) {

			response.sendRedirect("tickets?message=invalid_ticket");

			return;
		}

		request.setAttribute("ticket", ticket);

		request.getRequestDispatcher("ticketDetails.jsp").forward(request, response);
	}
}