package org.example.controller;

import org.example.dao.InvoiceDAO;
import org.example.dao.TableDAO;
import org.example.model.Invoice;
import org.example.model.Table;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet for displaying invoice details
 * Module 3: Sale staff views invoice for payment
 */
@WebServlet(name = "InvoiceDetailServlet", urlPatterns = {"/saleStaff/invoiceDetail"})
public class InvoiceDetailServlet extends HttpServlet {
    
    private InvoiceDAO invoiceDAO;
    private TableDAO tableDAO;
    
    @Override
    public void init() throws ServletException {
        invoiceDAO = new InvoiceDAO();
        tableDAO = new TableDAO();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Get table ID from request parameter
        String tableIdStr = request.getParameter("tableId");
        
        if (tableIdStr != null && !tableIdStr.isEmpty()) {
            try {
                int tableId = Integer.parseInt(tableIdStr);
                
                // Get table information
                Table table = tableDAO.getTableById(tableId);
                
                if (table != null) {
                    // Get invoice for this table
                    // For demo purposes, we'll use invoice ID 1 or 2 based on table
                    // In a real application, you would query based on table order
                    Invoice invoice = invoiceDAO.getInvoiceById(tableId <= 4 ? 1 : 2);
                    
                    if (invoice != null) {
                        request.setAttribute("table", table);
                        request.setAttribute("invoice", invoice);
                        
                        // Forward to invoice detail view
                        request.getRequestDispatcher("/WEB-INF/views/saleStaff/invoiceDetail.jsp")
                                .forward(request, response);
                    } else {
                        request.setAttribute("error", "No invoice found for this table");
                        request.getRequestDispatcher("/saleStaff/searchTable")
                                .forward(request, response);
                    }
                } else {
                    response.sendRedirect(request.getContextPath() + "/saleStaff/searchTable");
                }
                
            } catch (NumberFormatException e) {
                response.sendRedirect(request.getContextPath() + "/saleStaff/searchTable");
            }
        } else {
            response.sendRedirect(request.getContextPath() + "/saleStaff/searchTable");
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
    
    @Override
    public void destroy() {
        invoiceDAO = null;
        tableDAO = null;
    }
}

