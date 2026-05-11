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

@WebServlet("/delete-product")
public class DeleteProductServlet extends HttpServlet {

    private static final Logger LOG = Logger.getLogger(DeleteProductServlet.class.getName());
    private final ProductService productService = new ProductService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            requireAdmin(request);
            productService.deleteProduct(request.getParameter("id"));
            LOG.info("Product deleted by " + request.getAttribute("user"));
            response.sendRedirect(request.getContextPath() + "/home");
        } catch (AppException e) {
            response.setStatus(e.getStatus());
            request.setAttribute("errorMessage", e.getMessage());
            request.getRequestDispatcher("/error.jsp").forward(request, response);
        } catch (Exception e) {
            LOG.severe("Delete product failed: " + e.getMessage());
            request.setAttribute("errorMessage", "Unable to delete product");
            request.getRequestDispatcher("/error.jsp").forward(request, response);
        }
    }

    private void requireAdmin(HttpServletRequest request) {
        String role = (String) request.getAttribute("role");
        if (!"ADMIN".equalsIgnoreCase(role)) {
            throw new AppException(403, "Only admins can delete products");
        }
    }
}
