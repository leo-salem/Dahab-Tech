package com.saloom.task.controller;

import com.saloom.task.exception.AppException;
import com.saloom.task.service.ReviewService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.logging.Logger;

@WebServlet("/delete-review")
public class DeleteReviewServlet extends HttpServlet {

    private static final Logger LOG = Logger.getLogger(DeleteReviewServlet.class.getName());
    private final ReviewService reviewService = new ReviewService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String user = (String) request.getAttribute("user");
            int productId = reviewService.deleteOwnReview(request.getParameter("id"), user);
            LOG.info("Review deleted by " + user);
            response.sendRedirect(request.getContextPath() + "/product?id=" + productId);
        } catch (AppException e) {
            response.setStatus(e.getStatus());
            request.setAttribute("errorMessage", e.getMessage());
            request.getRequestDispatcher("/error.jsp").forward(request, response);
        } catch (Exception e) {
            LOG.severe("Delete review failed: " + e.getMessage());
            request.setAttribute("errorMessage", "Unable to delete review");
            request.getRequestDispatcher("/error.jsp").forward(request, response);
        }
    }
}
