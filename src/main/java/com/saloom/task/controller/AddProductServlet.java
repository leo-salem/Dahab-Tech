package com.saloom.task.controller;

import com.saloom.task.exception.AppException;
import com.saloom.task.service.ProductService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.logging.Logger;

@WebServlet("/add-product")
public class AddProductServlet extends HttpServlet {

    private static final Logger LOG = Logger.getLogger(AddProductServlet.class.getName());
    private final ProductService productService = new ProductService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            requireAdmin(request);
            productService.addProduct(
                    request.getParameter("item"),
                    request.getParameter("price"),
                    request.getParameter("description"));
            LOG.info("Product added by " + request.getAttribute("user"));
            response.sendRedirect(request.getContextPath() + "/home");
        } catch (AppException e) {
            response.setStatus(e.getStatus());
            request.setAttribute("errorMessage", e.getMessage());
            request.getRequestDispatcher("/error.jsp").forward(request, response);
        } catch (Exception e) {
            LOG.severe("Add product failed: " + e.getMessage());
            request.setAttribute("errorMessage", "Unable to add product");
            request.getRequestDispatcher("/error.jsp").forward(request, response);
        }
    }

    private void requireAdmin(HttpServletRequest request) {
        String role = (String) request.getAttribute("role");
        if (!"ADMIN".equalsIgnoreCase(role)) {
            throw new AppException(403, "Only admins can add products");
        }
    }
}
