package org.example.dao;

import org.example.model.Dish;
import org.example.model.DishOrder;
import org.example.model.Invoice;
import org.example.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO for Invoice operations
 */
public class InvoiceDAO {
    
    private Connection connection;
    
    public InvoiceDAO() {
    }
    
    /**
     * Get connection from DBConnection utility
     */
    private Connection getConnection() throws SQLException {
        return DBConnection.getInstance().getConnection();
    }
    
    /**
     * Find invoice by table name
     * @param tableName Table name to search
     * @return List of invoices
     */
    public List<Invoice> findInvoiceByTableName(String tableName) {
        List<Invoice> invoices = new ArrayList<>();
        String sql = "SELECT i.* FROM tblInvoice i " +
                    "JOIN tblPayment p ON i.id = p.invoiceId " +
                    "JOIN tblTableOrder tor ON p.tableOrderId = tor.id " +
                    "JOIN tblTable t ON tor.tableId = t.id " +
                    "WHERE t.description LIKE ? AND i.status = 'Pending'";
        
        try {
            connection = getConnection();
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, "%" + tableName + "%");
            
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                Invoice invoice = extractInvoiceFromResultSet(rs);
                invoices.add(invoice);
            }
            
            rs.close();
            ps.close();
            
        } catch (SQLException e) {
            System.err.println("Error finding invoice by table: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeConnection();
        }
        
        return invoices;
    }
    
    /**
     * Get invoice by ID with dish orders
     * @param invoiceId Invoice ID
     * @return Invoice object with dish orders
     */
    public Invoice getInvoiceById(int invoiceId) {
        Invoice invoice = null;
        String sql = "SELECT * FROM tblInvoice WHERE id = ?";
        
        try {
            connection = getConnection();
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, invoiceId);
            
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                invoice = extractInvoiceFromResultSet(rs);
                // Load dish orders for this invoice
                invoice.setDishOrders(getDishOrdersByInvoiceId(invoiceId));
            }
            
            rs.close();
            ps.close();
            
        } catch (SQLException e) {
            System.err.println("Error getting invoice by ID: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeConnection();
        }
        
        return invoice;
    }
    
    /**
     * Get dish orders for an invoice
     * @param invoiceId Invoice ID
     * @return List of dish orders
     */
    public List<DishOrder> getDishOrdersByInvoiceId(int invoiceId) {
        List<DishOrder> dishOrders = new ArrayList<>();
        String sql = "SELECT do.*, d.name, d.price, d.description, d.imageUrl " +
                    "FROM tblDishOrder do " +
                    "JOIN tblDish d ON do.dishId = d.id " +
                    "WHERE do.invoiceId = ?";
        
        try {
            connection = getConnection();
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, invoiceId);
            
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                DishOrder dishOrder = new DishOrder();
                dishOrder.setId(rs.getInt("id"));
                dishOrder.setEstimatedAmount(rs.getFloat("estimatedAmount"));
                dishOrder.setQuantity(rs.getFloat("quantity"));
                dishOrder.setInvoiceId(rs.getInt("invoiceId"));
                dishOrder.setDishId(rs.getInt("dishId"));
                
                // Create dish object
                Dish dish = new Dish();
                dish.setId(rs.getInt("dishId"));
                dish.setName(rs.getString("name"));
                dish.setPrice(rs.getFloat("price"));
                dish.setDescription(rs.getString("description"));
                dish.setImageUrl(rs.getString("imageUrl"));
                
                dishOrder.setDish(dish);
                dishOrders.add(dishOrder);
            }
            
            rs.close();
            ps.close();
            
        } catch (SQLException e) {
            System.err.println("Error getting dish orders: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeConnection();
        }
        
        return dishOrders;
    }
    
    /**
     * Update invoice status
     * @param invoiceId Invoice ID
     * @param status New status
     * @return true if successful
     */
    public boolean updateInvoiceStatus(int invoiceId, String status) {
        String sql = "UPDATE tblInvoice SET status = ? WHERE id = ?";
        
        try {
            connection = getConnection();
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, status);
            ps.setInt(2, invoiceId);
            
            int rowsAffected = ps.executeUpdate();
            ps.close();
            
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error updating invoice status: " + e.getMessage());
            e.printStackTrace();
            return false;
        } finally {
            closeConnection();
        }
    }
    
    /**
     * Create new invoice
     * @param invoice Invoice to create
     * @return Generated invoice ID or -1 if failed
     */
    public int createInvoice(Invoice invoice) {
        String sql = "INSERT INTO tblInvoice (status, totalInvoice) VALUES (?, ?)";
        
        try {
            connection = getConnection();
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, invoice.getStatus());
            ps.setFloat(2, invoice.getTotalInvoice());
            
            int rowsAffected = ps.executeUpdate();
            
            if (rowsAffected > 0) {
                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) {
                    int generatedId = rs.getInt(1);
                    rs.close();
                    ps.close();
                    return generatedId;
                }
            }
            
            ps.close();
            
        } catch (SQLException e) {
            System.err.println("Error creating invoice: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeConnection();
        }
        
        return -1;
    }
    
    /**
     * Extract Invoice object from ResultSet
     */
    private Invoice extractInvoiceFromResultSet(ResultSet rs) throws SQLException {
        Invoice invoice = new Invoice();
        invoice.setId(rs.getInt("id"));
        invoice.setStatus(rs.getString("status"));
        invoice.setCreatedTime(rs.getTimestamp("createdTime"));
        invoice.setTotalInvoice(rs.getFloat("totalInvoice"));
        return invoice;
    }
    
    /**
     * Close database connection
     */
    private void closeConnection() {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
                System.err.println("Error closing connection: " + e.getMessage());
            }
        }
    }
}

