package com.serviceflow.Controller;

import java.io.IOException;
import java.util.List;

import com.serviceflow.dao.UserDAO;
import com.serviceflow.modal.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/users")
public class UserListServlet extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		UserDAO dao = new UserDAO();

		List<User> users = dao.getAllUsers();

		request.setAttribute("usersList", users);

		request.getRequestDispatcher("users.jsp").forward(request, response);
	}
}