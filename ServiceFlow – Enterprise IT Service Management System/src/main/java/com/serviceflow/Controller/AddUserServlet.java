package com.serviceflow.Controller;

import java.io.IOException;

import com.serviceflow.dao.UserDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.mindrot.jbcrypt.BCrypt;

@WebServlet("/addUser")
public class AddUserServlet extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String name = request.getParameter("fullName");
		String email = request.getParameter("email");
		int roleId = Integer.parseInt(request.getParameter("roleId"));
		String password = request.getParameter("password");

		String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt(12));

		UserDAO dao = new UserDAO();

		String status = dao.addUser(name, email,  hashedPassword, roleId);

		if ("success".equals(status)) {

			response.sendRedirect("users");

		} else {

			request.setAttribute("message", "Unable to add user. Please try again.");

			request.getRequestDispatcher("addUser.jsp").forward(request, response);
		}
	}
}