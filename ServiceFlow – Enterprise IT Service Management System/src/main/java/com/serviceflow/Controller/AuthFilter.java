
package com.serviceflow.Controller;

import java.io.IOException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebFilter("/*")
public class AuthFilter implements Filter {

	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {

		HttpServletRequest req = (HttpServletRequest) request;
		HttpServletResponse res = (HttpServletResponse) response;

		// Get requested URL
		String path = req.getRequestURI().substring(req.getContextPath().length());

		// Allow login page and login servlet without authentication
		boolean isLoginRequest = path.equals("/login.jsp") || path.equals("/login") || path.equals("/logout");

		// Allow public login requests
		if (isLoginRequest) {
			chain.doFilter(request, response);
			return;
		}

		// Check existing session
		HttpSession session = req.getSession(false);

		if (session != null && session.getAttribute("userId") != null) {

			// Prevent browser from displaying cached protected pages
			res.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
			res.setHeader("Pragma", "no-cache");
			res.setDateHeader("Expires", 0);

			// User is logged in
			chain.doFilter(request, response);

		} else {

			// User is not logged in
			res.sendRedirect(req.getContextPath() + "/login.jsp");
		}
	}
}
