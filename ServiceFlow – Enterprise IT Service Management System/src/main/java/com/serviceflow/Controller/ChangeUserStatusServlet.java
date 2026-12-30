
package com.serviceflow.Controller;

import java.io.IOException;

import com.serviceflow.dao.UserDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/changeUserStatus")
public class ChangeUserStatusServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        int userId = Integer.parseInt(request.getParameter("userId"));

        String status = request.getParameter("status");

        if (!"ACTIVE".equals(status) && !"INACTIVE".equals(status)) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        UserDAO dao = new UserDAO();

        String result = dao.updateUserStatus(userId, status);

        response.sendRedirect("users");
    }
}
