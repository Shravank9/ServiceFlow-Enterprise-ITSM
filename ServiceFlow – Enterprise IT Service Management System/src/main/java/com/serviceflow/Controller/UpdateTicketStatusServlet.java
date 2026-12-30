package com.serviceflow.Controller;

import java.io.IOException;

import com.serviceflow.dao.TicketAccessDAO;
import com.serviceflow.dao.TicketStatusDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/updateTicketStatus")
public class UpdateTicketStatusServlet extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String ticketIdValue = request.getParameter("ticketId");
		String status = request.getParameter("status");
		String remarks = request.getParameter("remarks");

		int ticketId;

		// 1. Validate ticket ID
		try {
			ticketId = Integer.parseInt(ticketIdValue);

		} catch (NumberFormatException e) {

			response.sendRedirect("tickets?message=invalid_ticket");
			return;
		}

		// 2. Validate remarks
		if (remarks == null || remarks.trim().isEmpty()) {

			response.sendRedirect("ticketDetails?id=" + ticketId + "&message=remarks_required");
			return;
		}

		// 3. Get logged-in user's session
		HttpSession session = request.getSession(false);

		if (session == null || session.getAttribute("userId") == null || session.getAttribute("roleId") == null) {

			response.sendRedirect("login.jsp");
			return;
		}

		int userId = (Integer) session.getAttribute("userId");
		int roleId = (Integer) session.getAttribute("roleId");

		Integer teamIdValue = (Integer) session.getAttribute("teamId");

		int teamId = (teamIdValue == null) ? 0 : teamIdValue;

		// 4. Check ticket access
		TicketAccessDAO accessDAO = new TicketAccessDAO();

		boolean allowed = accessDAO.canAccessTicket(ticketId, userId, roleId, teamId);

		if (!allowed) {

			response.sendRedirect("tickets?message=access_denied");
			return;
		}

		// 5. Update ticket status
		TicketStatusDAO dao = new TicketStatusDAO();

		String result = dao.updateTicketStatus(ticketId, userId, status, remarks.trim());

		// 6. Handle result
		if ("success".equals(result)) {

			response.sendRedirect("ticketDetails?id=" + ticketId + "&message=status_updated");

		} else if ("same_status".equals(result)) {

			response.sendRedirect("ticketDetails?id=" + ticketId + "&message=same_status");

		} else if ("invalid_status".equals(result)) {

			response.sendRedirect("ticketDetails?id=" + ticketId + "&message=invalid_status");

		} else if ("invalid_transition".equals(result)) {

			response.sendRedirect("ticketDetails?id=" + ticketId + "&message=invalid_transition");

		} else if ("invalid_ticket".equals(result)) {

			response.sendRedirect("tickets?message=invalid_ticket");

		} else {

			response.sendRedirect("ticketDetails?id=" + ticketId + "&message=update_failed");
		}
	}
}