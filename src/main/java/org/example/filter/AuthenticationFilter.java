package org.example.filter;

import org.example.model.User;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * Authentication Filter to check user login for protected resources
 */
@WebFilter(filterName = "AuthenticationFilter", urlPatterns = {"/customer/*", "/saleStaff/*"})
public class AuthenticationFilter implements Filter {
    
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // Initialization if needed
    }
    
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        
        String uri = httpRequest.getRequestURI();
        String contextPath = httpRequest.getContextPath();
        
        // Allow login pages and logout without authentication
        if (uri.endsWith("/login") || uri.endsWith("/logout")) {
            chain.doFilter(request, response);
            return;
        }
        
        // Get session
        HttpSession session = httpRequest.getSession(false);
        
        // Check if user is logged in
        if (session == null || session.getAttribute("user") == null) {
            // Not logged in - redirect to appropriate login page
            if (uri.startsWith(contextPath + "/customer")) {
                httpResponse.sendRedirect(contextPath + "/customer/login");
            } else if (uri.startsWith(contextPath + "/saleStaff") || uri.startsWith(contextPath + "/staff")) {
                httpResponse.sendRedirect(contextPath + "/staff/login");
            } else {
                httpResponse.sendRedirect(contextPath + "/");
            }
            return;
        }
        
        // User is logged in - check if accessing correct area
        User user = (User) session.getAttribute("user");
        String userType = user.getUserType();
        
        // Customer trying to access customer area
        if (uri.startsWith(contextPath + "/customer") && "CUSTOMER".equals(userType)) {
            chain.doFilter(request, response);
            return;
        }
        
        // Staff trying to access staff area
        if ((uri.startsWith(contextPath + "/saleStaff") || uri.startsWith(contextPath + "/staff")) 
            && "STAFF".equals(userType)) {
            chain.doFilter(request, response);
            return;
        }
        
        // Wrong user type - redirect to appropriate area
        if ("CUSTOMER".equals(userType)) {
            httpResponse.sendRedirect(contextPath + "/customer/home");
        } else if ("STAFF".equals(userType)) {
            httpResponse.sendRedirect(contextPath + "/saleStaff/home");
        } else {
            httpResponse.sendRedirect(contextPath + "/");
        }
    }
    
    @Override
    public void destroy() {
        // Cleanup if needed
    }
}

