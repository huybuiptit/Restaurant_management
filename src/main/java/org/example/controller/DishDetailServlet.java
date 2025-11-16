package org.example.controller;

import org.example.dao.DishDAO;
import org.example.model.Dish;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet for displaying dish details
 * Module 1: Customer views dish details
 */
@WebServlet(name = "DishDetailServlet", urlPatterns = {"/dishDetail"})
public class DishDetailServlet extends HttpServlet {
    
    private DishDAO dishDAO;
    
    @Override
    public void init() throws ServletException {
        dishDAO = new DishDAO();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Get dish ID from request parameter
        String dishIdStr = request.getParameter("id");
        
        if (dishIdStr != null && !dishIdStr.isEmpty()) {
            try {
                int dishId = Integer.parseInt(dishIdStr);
                
                // Get dish by ID
                Dish dish = dishDAO.getDishById(dishId);
                
                if (dish != null) {
                    // Set dish as request attribute
                    request.setAttribute("dish", dish);
                    
                    // Forward to dish detail view
                    request.getRequestDispatcher("/WEB-INF/views/customer/dishDetail.jsp")
                            .forward(request, response);
                } else {
                    // Dish not found, redirect to search page
                    response.sendRedirect(request.getContextPath() + "/searchDish");
                }
                
            } catch (NumberFormatException e) {
                // Invalid dish ID format
                response.sendRedirect(request.getContextPath() + "/searchDish");
            }
        } else {
            // No dish ID provided, redirect to search page
            response.sendRedirect(request.getContextPath() + "/searchDish");
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
    
    @Override
    public void destroy() {
        dishDAO = null;
    }
}

