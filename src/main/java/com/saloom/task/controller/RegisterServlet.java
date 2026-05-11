package com.saloom.task.controller;

import com.saloom.task.exception.AppException;
import com.saloom.task.service.UserService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.logging.Logger;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private static final Logger LOG = Logger.getLogger(RegisterServlet.class.getName());
    private final UserService userService = new UserService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/register.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String username = request.getParameter("username");
            String password = request.getParameter("password");
            userService.register(username, password);
            LOG.info("New user registered: " + username);
            request.setAttribute("successMessage", "Registered successfully, you can sign in now");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
        } catch (AppException e) {
            LOG.warning("Registration failed: " + e.getMessage());
            response.setStatus(e.getStatus());
            request.setAttribute("errorMessage", e.getMessage());
            request.getRequestDispatcher("/register.jsp").forward(request, response);
        } catch (Exception e) {
            LOG.severe("Unexpected error during registration: " + e.getMessage());
            request.setAttribute("errorMessage", "Unable to register right now");
            request.getRequestDispatcher("/error.jsp").forward(request, response);
        }
    }
}
