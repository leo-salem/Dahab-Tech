package com.saloom.task.controller;

import com.saloom.task.exception.AppException;
import com.saloom.task.service.ProductService;
import com.saloom.task.service.ReviewService;
import com.saloom.task.util.Validator;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.logging.Logger;

@WebServlet("/product")
public class ProductDetailsServlet extends HttpServlet {

    private static final Logger LOG = Logger.getLogger(ProductDetailsServlet.class.getName());
    private final ProductService productService = new ProductService();
    private final ReviewService reviewService = new ReviewService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int id = Validator.requirePositiveInt(request.getParameter("id"), "id");
            request.setAttribute("product", productService.getProductById(id));
            request.setAttribute("reviews", reviewService.getReviewsForProduct(id));
            request.getRequestDispatcher("/views/product-details.jsp").forward(request, response);
        } catch (AppException e) {
            response.setStatus(e.getStatus());
            request.setAttribute("errorMessage", e.getMessage());
            request.getRequestDispatcher("/error.jsp").forward(request, response);
        } catch (Exception e) {
            LOG.severe("Product details failed: " + e.getMessage());
            request.setAttribute("errorMessage", "Unable to load product");
            request.getRequestDispatcher("/error.jsp").forward(request, response);
        }
    }
}
