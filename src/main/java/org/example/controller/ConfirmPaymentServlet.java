package org.example.controller;

import org.example.dao.InvoiceDAO;
import org.example.dao.PaymentMethodDAO;
import org.example.model.PaymentMethod;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet for confirming payment
 * Module 3: Sale staff confirms payment and completes transaction
 */
@WebServlet(name = "ConfirmPaymentServlet", urlPatterns = {"/saleStaff/confirmPayment"})
public class ConfirmPaymentServlet extends HttpServlet {
    
    private InvoiceDAO invoiceDAO;
    private PaymentMethodDAO paymentMethodDAO;
    
    @Override
    public void init() throws ServletException {
        invoiceDAO = new InvoiceDAO();
        paymentMethodDAO = new PaymentMethodDAO();
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Get parameters from request
        String invoiceIdStr = request.getParameter("invoiceId");
        String paymentMethodIdStr = request.getParameter("paymentMethodId");
        
        if (invoiceIdStr != null && paymentMethodIdStr != null) {
            try {
                int invoiceId = Integer.parseInt(invoiceIdStr);
                int paymentMethodId = Integer.parseInt(paymentMethodIdStr);
                
                // Get payment method details
                PaymentMethod paymentMethod = paymentMethodDAO.getPaymentMethodById(paymentMethodId);
                
                // Update invoice status to "Paid"
                boolean success = invoiceDAO.updateInvoiceStatus(invoiceId, "Paid");
                
                if (success && paymentMethod != null) {
                    // Set success message
                    request.setAttribute("message", "Payment successful!");
                    request.setAttribute("invoiceId", invoiceId);
                    request.setAttribute("paymentMethod", paymentMethod.getType());
                    
                    // Forward to confirmation page
                    request.getRequestDispatcher("/WEB-INF/views/saleStaff/confirmPayment.jsp")
                            .forward(request, response);
                } else {
                    // Payment failed
                    request.setAttribute("error", "Payment processing failed. Please try again.");
                    request.getRequestDispatcher("/saleStaff/searchTable")
                            .forward(request, response);
                }
                
            } catch (NumberFormatException e) {
                response.sendRedirect(request.getContextPath() + "/saleStaff/searchTable");
            }
        } else {
            response.sendRedirect(request.getContextPath() + "/saleStaff/searchTable");
        }
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Redirect to search table if accessed via GET
        response.sendRedirect(request.getContextPath() + "/saleStaff/searchTable");
    }
    
    @Override
    public void destroy() {
        invoiceDAO = null;
        paymentMethodDAO = null;
    }
}

