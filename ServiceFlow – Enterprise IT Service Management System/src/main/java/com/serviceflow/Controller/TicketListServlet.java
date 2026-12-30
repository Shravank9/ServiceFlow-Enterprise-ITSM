
package com.serviceflow.Controller;

import java.io.IOException;
import java.util.List;

import com.serviceflow.dao.TicketDAO;
import com.serviceflow.modal.Ticket;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/tickets")
public class TicketListServlet extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);

		if (session == null || session.getAttribute("userId") == null || session.getAttribute("roleId") == null) {

			response.sendRedirect("login.jsp");
			return;
		}

		int userId = (Integer) session.getAttribute("userId");

		int roleId = (Integer) session.getAttribute("roleId");

		Integer teamIdValue = (Integer) session.getAttribute("teamId");

		int teamId = (teamIdValue == null) ? 0 : teamIdValue;

		TicketDAO dao = new TicketDAO();

		List<Ticket> tickets = dao.getTicketsByUser(userId, roleId, teamId);

		request.setAttribute("ticketsList", tickets);

		request.getRequestDispatcher("tickets.jsp").forward(request, response);
	}
}
