package org.example.model;

import java.io.Serializable;
import java.sql.Date;
import java.sql.Time;

/**
 * TableOrder Entity - Represents a table order/reservation
 */
public class TableOrder implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private int id;
    private Date dateOrder;
    private Time checkInTime;
    private Time checkOutTime;
    private String status;
    private int tableId;
    private int customerId;
    private Table table; // Related table object
    
    // Constructors
    public TableOrder() {
    }
    
    public TableOrder(int id, Date dateOrder, Time checkInTime, Time checkOutTime, 
                      String status, int tableId, int customerId) {
        this.id = id;
        this.dateOrder = dateOrder;
        this.checkInTime = checkInTime;
        this.checkOutTime = checkOutTime;
        this.status = status;
        this.tableId = tableId;
        this.customerId = customerId;
    }
    
    // Getters and Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public Date getDateOrder() {
        return dateOrder;
    }
    
    public void setDateOrder(Date dateOrder) {
        this.dateOrder = dateOrder;
    }
    
    public Time getCheckInTime() {
        return checkInTime;
    }
    
    public void setCheckInTime(Time checkInTime) {
        this.checkInTime = checkInTime;
    }
    
    public Time getCheckOutTime() {
        return checkOutTime;
    }
    
    public void setCheckOutTime(Time checkOutTime) {
        this.checkOutTime = checkOutTime;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public int getTableId() {
        return tableId;
    }
    
    public void setTableId(int tableId) {
        this.tableId = tableId;
    }
    
    public int getCustomerId() {
        return customerId;
    }
    
    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }
    
    public Table getTable() {
        return table;
    }
    
    public void setTable(Table table) {
        this.table = table;
    }
    
    @Override
    public String toString() {
        return "TableOrder{" +
                "id=" + id +
                ", dateOrder=" + dateOrder +
                ", checkInTime=" + checkInTime +
                ", checkOutTime=" + checkOutTime +
                ", status='" + status + '\'' +
                ", tableId=" + tableId +
                ", customerId=" + customerId +
                ", table=" + table +
                '}';
    }
}

