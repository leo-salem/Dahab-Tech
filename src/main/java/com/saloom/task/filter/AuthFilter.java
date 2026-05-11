package com.saloom.task.filter;

import com.auth0.jwt.interfaces.DecodedJWT;
import com.saloom.task.exception.AppException;
import com.saloom.task.util.JwtUtil;
import com.saloom.task.util.RateLimiter;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.Set;
import java.util.logging.Logger;

@WebFilter("/*")
public class AuthFilter implements Filter {

    private static final Logger LOG = Logger.getLogger(AuthFilter.class.getName());

    private static final Set<String> PUBLIC_PATHS = Set.of(
            "/", "/index.jsp",
            "/login", "/login.jsp",
            "/register", "/register.jsp",
            "/error.jsp", "/404.jsp", "/access-denied.jsp"
    );

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;

        String contextPath = request.getContextPath();
        String fullUri = request.getRequestURI();
        String path = fullUri.substring(contextPath.length());

        if (path.isEmpty()) {
            path = "/";
        }

        LOG.info("Incoming request: " + path);

        if (isPublic(path)) {
            chain.doFilter(request, response);
            return;
        }

        String user = null;
        String role = null;

        HttpSession session = request.getSession(false);
        if (session != null && session.getAttribute("user") != null) {
            user = (String) session.getAttribute("user");
            role = (String) session.getAttribute("role");
        }

        if (user == null) {
            String token = readToken(request);
            if (token != null) {
                try {
                    DecodedJWT jwt = JwtUtil.verify(token);
                    user = jwt.getClaim("user").asString();
                    role = jwt.getClaim("role").asString();
                } catch (Exception e) {
                    LOG.warning("Invalid JWT: " + e.getMessage());
                }
            }
        }

        if (user == null) {
            LOG.warning("Unauthorized request: " + path);
            response.sendRedirect(contextPath + "/login");
            return;
        }

        try {
            RateLimiter.check(user);
        } catch (AppException e) {
            response.setStatus(e.getStatus());
            request.setAttribute("errorMessage", e.getMessage());
            request.getRequestDispatcher("/error.jsp").forward(request, response);
            return;
        }

        request.setAttribute("user", user);
        request.setAttribute("role", role == null ? "USER" : role);
        chain.doFilter(request, response);
    }

    private boolean isPublic(String path) {
        if (PUBLIC_PATHS.contains(path)) return true;
        if (path.startsWith("/static/")) return true;
        if (path.endsWith(".css") || path.endsWith(".js") || path.endsWith(".ico")) return true;
        return false;
    }

    private String readToken(HttpServletRequest request) {
        String header = request.getHeader("Authorization");
        if (header != null && header.startsWith("Bearer ")) {
            return header.substring(7);
        }
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie c : cookies) {
                if ("JWT_TOKEN".equals(c.getName())) {
                    return c.getValue();
                }
            }
        }
        return request.getParameter("token");
    }
}
