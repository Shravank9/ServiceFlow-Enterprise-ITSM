package com.serviceflow.Controller;

import java.io.IOException;
import java.util.List;

import com.serviceflow.dao.TicketAccessDAO;
import com.serviceflow.dao.TicketHistoryDAO;
import com.serviceflow.modal.TicketHistory;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/ticketHistory")
public class TicketHistoryServlet extends HttpServlet {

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

		// Get logged-in user's session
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

		// Fetch ticket history
		TicketHistoryDAO dao = new TicketHistoryDAO();

		List<TicketHistory> historyList = dao.getHistoryByTicketId(ticketId);

		request.setAttribute("historyList", historyList);
		request.setAttribute("ticketId", ticketId);

		request.getRequestDispatcher("ticketHistory.jsp").forward(request, response);
	}
}