
package com.serviceflow.Controller;

import java.io.IOException;

import com.serviceflow.dao.UserDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/updateUser")
public class UpdateUserServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        int userId = Integer.parseInt(request.getParameter("userId"));

        String name = request.getParameter("fullName");

        String email = request.getParameter("email");

        int roleId = Integer.parseInt(request.getParameter("roleId"));

        UserDAO dao = new UserDAO();

        String status = dao.updateUser(userId, name, email, roleId);
        if ("success".equals(status)) {

            response.sendRedirect("users");

        } else {

            response.sendRedirect("editUser?id=" + userId);
        }
    }
}
