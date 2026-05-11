package com.saloom.task.controller;

import com.saloom.task.exception.AppException;
import com.saloom.task.model.User;
import com.saloom.task.service.UserService;
import com.saloom.task.util.JwtUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.logging.Logger;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final Logger LOG = Logger.getLogger(LoginServlet.class.getName());
    private final UserService userService = new UserService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String username = request.getParameter("username");
            String password = request.getParameter("password");
            User user = userService.authenticate(username, password);

            HttpSession session = request.getSession(true);
            session.setAttribute("user", user.getUsername());
            session.setAttribute("role", user.getRole());

            String token = JwtUtil.createToken(user.getUsername(), user.getRole());
            Cookie cookie = new Cookie("JWT_TOKEN", token);
            cookie.setPath(request.getContextPath().isEmpty() ? "/" : request.getContextPath());
            cookie.setHttpOnly(true);
            cookie.setMaxAge(60 * 60);
            response.addCookie(cookie);

            LOG.info("User signed in: " + user.getUsername());
            response.sendRedirect(request.getContextPath() + "/home");
        } catch (AppException e) {
            LOG.warning("Login failed: " + e.getMessage());
            response.setStatus(e.getStatus());
            request.setAttribute("errorMessage", e.getMessage());
            request.getRequestDispatcher("/login.jsp").forward(request, response);
        } catch (Exception e) {
            LOG.severe("Unexpected error during login: " + e.getMessage());
            request.setAttribute("errorMessage", "Unable to sign in right now");
            request.getRequestDispatcher("/error.jsp").forward(request, response);
        }
    }
}
