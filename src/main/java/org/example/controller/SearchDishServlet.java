package org.example.controller;

import org.example.dao.DishDAO;
import org.example.model.Dish;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * Servlet for handling dish search functionality
 * Module 1: Customer searches for dish information
 */
@WebServlet(name = "SearchDishServlet", urlPatterns = {"/searchDish"})
public class SearchDishServlet extends HttpServlet {
    
    private DishDAO dishDAO;
    
    @Override
    public void init() throws ServletException {
        dishDAO = new DishDAO();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Get search keyword from request
        String keyword = request.getParameter("keyword");
        
        List<Dish> dishes;
        
        if (keyword != null && !keyword.trim().isEmpty()) {
            // Search dishes by keyword
            dishes = dishDAO.searchDish(keyword.trim());
            request.setAttribute("keyword", keyword);
        } else {
            // If no keyword, show all dishes
            dishes = dishDAO.getAllDishes();
        }
        
        // Set dishes list as request attribute
        request.setAttribute("dishes", dishes);
        
        // Forward to search dish view
        request.getRequestDispatcher("/WEB-INF/views/customer/searchDish.jsp")
                .forward(request, response);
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

