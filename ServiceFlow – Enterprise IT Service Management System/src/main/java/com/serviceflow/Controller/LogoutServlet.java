
package com.serviceflow.Controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		// Get existing session without creating a new one
		HttpSession session = request.getSession(false);

		// Invalidate session if it exists
		if (session != null) {
			session.invalidate();
		}

		// Redirect to login page
		response.sendRedirect("login.jsp");
	}
}
