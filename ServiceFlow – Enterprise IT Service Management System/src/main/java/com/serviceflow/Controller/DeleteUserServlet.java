
package com.serviceflow.Controller;

import java.io.IOException;

import com.serviceflow.dao.UserDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/deleteUser")
public class DeleteUserServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        int userId = Integer.parseInt(request.getParameter("id"));

        UserDAO dao = new UserDAO();

        String status = dao.deleteUser(userId);

        if ("success".equals(status)) {

            response.sendRedirect("users");

        } else {

            response.sendRedirect("users");
        }
    }
}
