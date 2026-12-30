package com.serviceflow.Controller;

import java.io.IOException;

import com.serviceflow.dao.TicketAccessDAO;
import com.serviceflow.dao.TicketCommentDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/addComment")
public class AddCommentServlet extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String ticketIdValue = request.getParameter("ticketId");
		String comment = request.getParameter("comment");

		int ticketId;

		// 1. Validate ticket ID
		try {
			ticketId = Integer.parseInt(ticketIdValue);

		} catch (NumberFormatException e) {

			response.sendRedirect("tickets?message=invalid_ticket");
			return;
		}

		// 2. Validate comment
		if (comment == null || comment.trim().isEmpty()) {

			response.sendRedirect("ticketComments?id=" + ticketId + "&message=empty_comment");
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

		// 5. Add comment
		TicketCommentDAO dao = new TicketCommentDAO();

		String status = dao.addComment(ticketId, userId, comment.trim());

		// 6. Handle result
		if ("success".equals(status)) {

			response.sendRedirect("ticketComments?id=" + ticketId + "&message=comment_added");

		} else {

			response.sendRedirect("ticketComments?id=" + ticketId + "&message=comment_failed");
		}
	}
}