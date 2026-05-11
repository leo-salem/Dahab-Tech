package com.saloom.task.controller;

import com.saloom.task.exception.AppException;
import com.saloom.task.service.UserService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.logging.Logger;

@WebServlet("/delete-account")
public class DeleteAccountServlet extends HttpServlet {

    private static final Logger LOG = Logger.getLogger(DeleteAccountServlet.class.getName());
    private final UserService userService = new UserService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String user = (String) request.getAttribute("user");
            userService.deleteAccount(user);
            HttpSession session = request.getSession(false);
            if (session != null) {
                session.invalidate();
            }
            Cookie clear = new Cookie("JWT_TOKEN", "");
            clear.setPath(request.getContextPath().isEmpty() ? "/" : request.getContextPath());
            clear.setMaxAge(0);
            response.addCookie(clear);
            LOG.info("Account deleted: " + user);
            response.sendRedirect(request.getContextPath() + "/login");
        } catch (AppException e) {
            response.setStatus(e.getStatus());
            request.setAttribute("errorMessage", e.getMessage());
            request.getRequestDispatcher("/error.jsp").forward(request, response);
        } catch (Exception e) {
            LOG.severe("Delete account failed: " + e.getMessage());
            request.setAttribute("errorMessage", "Unable to delete account");
            request.getRequestDispatcher("/error.jsp").forward(request, response);
        }
    }
}
