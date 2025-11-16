package org.example.model;

import java.io.Serializable;

/**
 * Payment Entity - Links Invoice with Payment Method
 */
public class Payment implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private int id;
    private int invoiceId;
    private int paymentMethodId;
    private int saleStaffId;
    private int tableOrderId;
    
    // Constructors
    public Payment() {
    }
    
    public Payment(int id, int invoiceId, int paymentMethodId, int saleStaffId, int tableOrderId) {
        this.id = id;
        this.invoiceId = invoiceId;
        this.paymentMethodId = paymentMethodId;
        this.saleStaffId = saleStaffId;
        this.tableOrderId = tableOrderId;
    }
    
    // Getters and Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public int getInvoiceId() {
        return invoiceId;
    }
    
    public void setInvoiceId(int invoiceId) {
        this.invoiceId = invoiceId;
    }
    
    public int getPaymentMethodId() {
        return paymentMethodId;
    }
    
    public void setPaymentMethodId(int paymentMethodId) {
        this.paymentMethodId = paymentMethodId;
    }
    
    public int getSaleStaffId() {
        return saleStaffId;
    }
    
    public void setSaleStaffId(int saleStaffId) {
        this.saleStaffId = saleStaffId;
    }
    
    public int getTableOrderId() {
        return tableOrderId;
    }
    
    public void setTableOrderId(int tableOrderId) {
        this.tableOrderId = tableOrderId;
    }
    
    @Override
    public String toString() {
        return "Payment{" +
                "id=" + id +
                ", invoiceId=" + invoiceId +
                ", paymentMethodId=" + paymentMethodId +
                ", saleStaffId=" + saleStaffId +
                ", tableOrderId=" + tableOrderId +
                '}';
    }
}

