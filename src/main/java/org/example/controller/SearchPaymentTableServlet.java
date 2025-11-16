package org.example.controller;

import org.example.dao.TableDAO;
import org.example.model.Table;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * Servlet for searching payment table
 * Module 3: Sale staff searches for table to process payment
 */
@WebServlet(name = "SearchPaymentTableServlet", urlPatterns = {"/saleStaff/searchTable"})
public class SearchPaymentTableServlet extends HttpServlet {
    
    private TableDAO tableDAO;
    
    @Override
    public void init() throws ServletException {
        tableDAO = new TableDAO();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Get table name from request
        String tableName = request.getParameter("tableName");
        
        List<Table> tables;
        
        if (tableName != null && !tableName.trim().isEmpty()) {
            // Search tables by name
            tables = tableDAO.searchTableByName(tableName.trim());
            request.setAttribute("tableName", tableName);
        } else {
            // If no search term, show all tables
            tables = tableDAO.getAllTables();
        }
        
        // Set tables list as request attribute
        request.setAttribute("tables", tables);
        
        // Forward to search payment table view
        request.getRequestDispatcher("/WEB-INF/views/saleStaff/searchPaymentTable.jsp")
                .forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
    
    @Override
    public void destroy() {
        tableDAO = null;
    }
}

