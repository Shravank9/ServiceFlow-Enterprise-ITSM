
package com.serviceflow.Controller;

import java.io.IOException;

import com.serviceflow.dao.UserDAO;
import com.serviceflow.modal.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String email = request.getParameter("email");
		String password = request.getParameter("password");

		// Validate empty fields
		if (email == null || email.trim().isEmpty() || password == null || password.isEmpty()) {

			request.setAttribute("message", "Please enter email and password.");

			request.getRequestDispatcher("login.jsp").forward(request, response);

			return;
		}

		// Validate user credentials
		UserDAO dao = new UserDAO();

		User user = dao.validateLogin(email.trim(), password);

		if (user != null) {

			// Create session
			HttpSession session = request.getSession();

			session.setAttribute("userId", user.getUserId());
			session.setAttribute("fullName", user.getFullName());
			session.setAttribute("email", user.getEmail());
			session.setAttribute("roleId", user.getRoleId());
			session.setAttribute("teamId", user.getTeamId());

			// Redirect to dashboard
			response.sendRedirect("dashboard");

		} else {

			request.setAttribute("message", "Invalid email or password, or account is inactive.");

			request.getRequestDispatcher("login.jsp").forward(request, response);
		}
	}
}
