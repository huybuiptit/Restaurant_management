package org.example.controller;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet for sale staff home page
 * Module 3: Sale staff entry point
 */
@WebServlet(name = "SaleStaffHomeServlet", urlPatterns = {"/saleStaff", "/saleStaff/home"})
public class SaleStaffHomeServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Forward to sale staff home view
        request.getRequestDispatcher("/WEB-INF/views/saleStaff/home.jsp")
                .forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}

