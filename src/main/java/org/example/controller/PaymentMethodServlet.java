package org.example.controller;

import org.example.dao.PaymentMethodDAO;
import org.example.model.PaymentMethod;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * Servlet for displaying payment methods
 * Module 3: Sale staff selects payment method
 */
@WebServlet(name = "PaymentMethodServlet", urlPatterns = {"/saleStaff/paymentMethod"})
public class PaymentMethodServlet extends HttpServlet {
    
    private PaymentMethodDAO paymentMethodDAO;
    
    @Override
    public void init() throws ServletException {
        paymentMethodDAO = new PaymentMethodDAO();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Get invoice ID from request
        String invoiceIdStr = request.getParameter("invoiceId");
        String tableIdStr = request.getParameter("tableId");
        
        if (invoiceIdStr != null && tableIdStr != null) {
            try {
                int invoiceId = Integer.parseInt(invoiceIdStr);
                int tableId = Integer.parseInt(tableIdStr);
                
                // Get all payment methods
                List<PaymentMethod> paymentMethods = paymentMethodDAO.getAllPaymentMethods();
                
                request.setAttribute("invoiceId", invoiceId);
                request.setAttribute("tableId", tableId);
                request.setAttribute("paymentMethods", paymentMethods);
                
                // Forward to payment method selection view
                request.getRequestDispatcher("/WEB-INF/views/saleStaff/paymentMethod.jsp")
                        .forward(request, response);
                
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
        paymentMethodDAO = null;
    }
}

