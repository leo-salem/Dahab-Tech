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

@WebServlet("/home")
public class HomeServlet extends HttpServlet {

    private static final Logger LOG = Logger.getLogger(HomeServlet.class.getName());
    private final ProductService productService = new ProductService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            long start = System.currentTimeMillis();
            request.setAttribute("products", productService.getAllProducts());
            LOG.info("Home rendered in " + (System.currentTimeMillis() - start) + " ms");
            request.getRequestDispatcher("/views/home.jsp").forward(request, response);
        } catch (AppException e) {
            response.setStatus(e.getStatus());
            request.setAttribute("errorMessage", e.getMessage());
            request.getRequestDispatcher("/error.jsp").forward(request, response);
        } catch (Exception e) {
            LOG.severe("Home failed: " + e.getMessage());
            request.setAttribute("errorMessage", "Unable to load home page");
            request.getRequestDispatcher("/error.jsp").forward(request, response);
        }
    }
}
