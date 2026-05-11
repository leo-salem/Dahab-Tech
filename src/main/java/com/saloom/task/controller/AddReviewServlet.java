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

@WebServlet("/add-review")
public class AddReviewServlet extends HttpServlet {

    private static final Logger LOG = Logger.getLogger(AddReviewServlet.class.getName());
    private final ReviewService reviewService = new ReviewService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String productIdRaw = request.getParameter("productId");
        try {
            String user = (String) request.getAttribute("user");
            String comment = request.getParameter("comment");
            reviewService.addReview(productIdRaw, user, comment);
            LOG.info("Review added by " + user + " on product " + productIdRaw);
            response.sendRedirect(request.getContextPath() + "/product?id=" + productIdRaw);
        } catch (AppException e) {
            response.setStatus(e.getStatus());
            request.setAttribute("errorMessage", e.getMessage());
            request.getRequestDispatcher("/error.jsp").forward(request, response);
        } catch (Exception e) {
            LOG.severe("Add review failed: " + e.getMessage());
            request.setAttribute("errorMessage", "Unable to submit review");
            request.getRequestDispatcher("/error.jsp").forward(request, response);
        }
    }
}
