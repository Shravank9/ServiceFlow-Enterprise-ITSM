package com.serviceflow.Controller;

import java.io.IOException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebFilter(urlPatterns = { "/users", "/addUser", "/editUser", "/updateUser", "/deleteUser", "/changeUserStatus",

		"/assignTicket", "/saveTicketAssignment",

		"/updateTicketStatus", "/addComment" })
public class RoleFilter implements Filter {

	@Override
	public void doFilter(jakarta.servlet.ServletRequest request, jakarta.servlet.ServletResponse response,
			FilterChain chain) throws IOException, ServletException {

		HttpServletRequest req = (HttpServletRequest) request;
		HttpServletResponse res = (HttpServletResponse) response;

		HttpSession session = req.getSession(false);

		if (session == null || session.getAttribute("roleId") == null) {
			res.sendRedirect(req.getContextPath() + "/login.jsp");
			return;
		}

		int roleId = (Integer) session.getAttribute("roleId");

		String path = req.getRequestURI().substring(req.getContextPath().length());

		boolean allowed = false;

		// ADMIN: Can perform all these operations
		if (roleId == 4) {
			allowed = true;
		}

		// TEAM LEAD
		else if (roleId == 3) {

			if (path.equals("/assignTicket") || path.equals("/saveTicketAssignment")
					|| path.equals("/updateTicketStatus") || path.equals("/addComment")) {

				allowed = true;
			}
		}

		// SUPPORT AGENT
		else if (roleId == 2) {

			if (path.equals("/updateTicketStatus") || path.equals("/addComment")) {

				allowed = true;
			}
		}

		// EMPLOYEE
		else if (roleId == 1) {

			if (path.equals("/addComment")) {
				allowed = true;
			}
		}

		if (allowed) {
			chain.doFilter(request, response);
		} else {
			res.sendRedirect(req.getContextPath() + "/dashboard?message=access_denied");
		}
	}
}