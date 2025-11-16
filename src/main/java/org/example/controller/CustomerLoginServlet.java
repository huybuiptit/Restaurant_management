package org.example.controller;

import org.example.dao.UserDAO;
import org.example.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * Servlet for customer login
 */
@WebServlet(name = "CustomerLoginServlet", urlPatterns = {"/customer/login"})
public class CustomerLoginServlet extends HttpServlet {
    
    private UserDAO userDAO;
    
    @Override
    public void init() throws ServletException {
        userDAO = new UserDAO();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Check if already logged in
        HttpSession session = request.getSession(false);
        if (session != null && session.getAttribute("user") != null) {
            User user = (User) session.getAttribute("user");
            if ("CUSTOMER".equals(user.getUserType())) {
                response.sendRedirect(request.getContextPath() + "/customer/home");
                return;
            }
        }
        
        // Show login page
        request.getRequestDispatcher("/WEB-INF/views/customer/login.jsp")
                .forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        
        // Validate input
        if (username == null || username.trim().isEmpty() || 
            password == null || password.trim().isEmpty()) {
            request.setAttribute("error", "Vui lòng nhập đầy đủ thông tin!");
            request.getRequestDispatcher("/WEB-INF/views/customer/login.jsp")
                    .forward(request, response);
            return;
        }
        
        // Authenticate user
        User user = userDAO.authenticateUser(username.trim(), password, "CUSTOMER");
        
        if (user != null) {
            // Login successful - create session
            HttpSession session = request.getSession(true);
            session.setAttribute("user", user);
            session.setAttribute("userType", "CUSTOMER");
            session.setMaxInactiveInterval(30 * 60); // 30 minutes
            
            // Redirect to customer home
            response.sendRedirect(request.getContextPath() + "/customer/home");
        } else {
            // Login failed
            request.setAttribute("error", "Sai tên đăng nhập hoặc mật khẩu!");
            request.setAttribute("username", username);
            request.getRequestDispatcher("/WEB-INF/views/customer/login.jsp")
                    .forward(request, response);
        }
    }
    
    @Override
    public void destroy() {
        userDAO = null;
    }
}

