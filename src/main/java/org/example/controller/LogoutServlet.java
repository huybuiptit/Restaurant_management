package org.example.controller;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * Servlet for user logout
 */
@WebServlet(name = "LogoutServlet", urlPatterns = {"/logout"})
public class LogoutServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Get user type before destroying session
        HttpSession session = request.getSession(false);
        String redirectPage = "/";
        
        if (session != null) {
            String userType = (String) session.getAttribute("userType");
            
            // Invalidate session
            session.invalidate();
            
            // Determine redirect page
            if ("CUSTOMER".equals(userType)) {
                redirectPage = "/customer/login";
            } else if ("STAFF".equals(userType)) {
                redirectPage = "/staff/login";
            }
        }
        
        // Redirect to login page
        response.sendRedirect(request.getContextPath() + redirectPage);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}

