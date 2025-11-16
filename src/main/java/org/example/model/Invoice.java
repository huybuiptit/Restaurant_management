package org.example.model;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

/**
 * Invoice Entity - Represents an invoice/bill
 */
public class Invoice implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private int id;
    private String status;
    private Timestamp createdTime;
    private float totalInvoice;
    private List<DishOrder> dishOrders;
    
    // Constructors
    public Invoice() {
        this.dishOrders = new ArrayList<>();
    }
    
    public Invoice(int id, String status, Timestamp createdTime, float totalInvoice) {
        this.id = id;
        this.status = status;
        this.createdTime = createdTime;
        this.totalInvoice = totalInvoice;
        this.dishOrders = new ArrayList<>();
    }
    
    // Getters and Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public Timestamp getCreatedTime() {
        return createdTime;
    }
    
    public void setCreatedTime(Timestamp createdTime) {
        this.createdTime = createdTime;
    }
    
    public float getTotalInvoice() {
        return totalInvoice;
    }
    
    public void setTotalInvoice(float totalInvoice) {
        this.totalInvoice = totalInvoice;
    }
    
    public List<DishOrder> getDishOrders() {
        return dishOrders;
    }
    
    public void setDishOrders(List<DishOrder> dishOrders) {
        this.dishOrders = dishOrders;
    }
    
    public void addDishOrder(DishOrder dishOrder) {
        this.dishOrders.add(dishOrder);
    }
    
    @Override
    public String toString() {
        return "Invoice{" +
                "id=" + id +
                ", status='" + status + '\'' +
                ", createdTime=" + createdTime +
                ", totalInvoice=" + totalInvoice +
                ", dishOrders=" + dishOrders +
                '}';
    }
}

