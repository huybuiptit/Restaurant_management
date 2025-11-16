package org.example.model;

import java.io.Serializable;

/**
 * Table Entity - Represents a restaurant table
 */
public class Table implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private int id;
    private String description;
    private int amountSeat;
    private String status;
    
    // Constructors
    public Table() {
    }
    
    public Table(int id, String description, int amountSeat, String status) {
        this.id = id;
        this.description = description;
        this.amountSeat = amountSeat;
        this.status = status;
    }
    
    // Getters and Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public int getAmountSeat() {
        return amountSeat;
    }
    
    public void setAmountSeat(int amountSeat) {
        this.amountSeat = amountSeat;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    @Override
    public String toString() {
        return "Table{" +
                "id=" + id +
                ", description='" + description + '\'' +
                ", amountSeat=" + amountSeat +
                ", status='" + status + '\'' +
                '}';
    }
}

