package org.example.model;

import java.io.Serializable;

/**
 * DishOrder Entity - Represents items in an invoice
 */
public class DishOrder implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private int id;
    private float estimatedAmount;
    private float quantity;
    private int invoiceId;
    private int dishId;
    private Dish dish; // Related dish object
    
    // Constructors
    public DishOrder() {
    }
    
    public DishOrder(int id, float estimatedAmount, float quantity, int invoiceId, int dishId) {
        this.id = id;
        this.estimatedAmount = estimatedAmount;
        this.quantity = quantity;
        this.invoiceId = invoiceId;
        this.dishId = dishId;
    }
    
    // Getters and Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public float getEstimatedAmount() {
        return estimatedAmount;
    }
    
    public void setEstimatedAmount(float estimatedAmount) {
        this.estimatedAmount = estimatedAmount;
    }
    
    public float getQuantity() {
        return quantity;
    }
    
    public void setQuantity(float quantity) {
        this.quantity = quantity;
    }
    
    public int getInvoiceId() {
        return invoiceId;
    }
    
    public void setInvoiceId(int invoiceId) {
        this.invoiceId = invoiceId;
    }
    
    public int getDishId() {
        return dishId;
    }
    
    public void setDishId(int dishId) {
        this.dishId = dishId;
    }
    
    public Dish getDish() {
        return dish;
    }
    
    public void setDish(Dish dish) {
        this.dish = dish;
    }
    
    @Override
    public String toString() {
        return "DishOrder{" +
                "id=" + id +
                ", estimatedAmount=" + estimatedAmount +
                ", quantity=" + quantity +
                ", invoiceId=" + invoiceId +
                ", dishId=" + dishId +
                ", dish=" + dish +
                '}';
    }
}

