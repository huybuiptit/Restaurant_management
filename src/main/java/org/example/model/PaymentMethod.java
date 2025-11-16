package org.example.model;

import java.io.Serializable;

/**
 * PaymentMethod Entity - Represents payment methods
 */
public class PaymentMethod implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private int id;
    private String type;
    private String status;
    
    // Constructors
    public PaymentMethod() {
    }
    
    public PaymentMethod(int id, String type, String status) {
        this.id = id;
        this.type = type;
        this.status = status;
    }
    
    // Getters and Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getType() {
        return type;
    }
    
    public void setType(String type) {
        this.type = type;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    @Override
    public String toString() {
        return "PaymentMethod{" +
                "id=" + id +
                ", type='" + type + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}

