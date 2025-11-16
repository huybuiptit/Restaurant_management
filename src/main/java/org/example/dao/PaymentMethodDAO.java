package org.example.dao;

import org.example.model.PaymentMethod;
import org.example.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO for PaymentMethod operations
 */
public class PaymentMethodDAO {
    
    private Connection connection;
    
    public PaymentMethodDAO() {
    }
    
    /**
     * Get connection from DBConnection utility
     */
    private Connection getConnection() throws SQLException {
        return DBConnection.getInstance().getConnection();
    }
    
    /**
     * Get all payment methods
     * @return List of all payment methods
     */
    public List<PaymentMethod> getAllPaymentMethods() {
        List<PaymentMethod> methods = new ArrayList<>();
        String sql = "SELECT * FROM tblPaymentMethod WHERE status = 'Active' ORDER BY type";
        
        try {
            connection = getConnection();
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                PaymentMethod method = new PaymentMethod();
                method.setId(rs.getInt("id"));
                method.setType(rs.getString("type"));
                method.setStatus(rs.getString("status"));
                methods.add(method);
            }
            
            rs.close();
            stmt.close();
            
        } catch (SQLException e) {
            System.err.println("Error getting payment methods: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeConnection();
        }
        
        return methods;
    }
    
    /**
     * Get payment method by ID
     * @param id Payment method ID
     * @return PaymentMethod object or null if not found
     */
    public PaymentMethod getPaymentMethodById(int id) {
        PaymentMethod method = null;
        String sql = "SELECT * FROM tblPaymentMethod WHERE id = ?";
        
        try {
            connection = getConnection();
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, id);
            
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                method = new PaymentMethod();
                method.setId(rs.getInt("id"));
                method.setType(rs.getString("type"));
                method.setStatus(rs.getString("status"));
            }
            
            rs.close();
            ps.close();
            
        } catch (SQLException e) {
            System.err.println("Error getting payment method by ID: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeConnection();
        }
        
        return method;
    }
    
    /**
     * Add new payment method
     * @param method PaymentMethod to add
     * @return true if successful
     */
    public boolean addPaymentMethod(PaymentMethod method) {
        String sql = "INSERT INTO tblPaymentMethod (type, status) VALUES (?, ?)";
        
        try {
            connection = getConnection();
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, method.getType());
            ps.setString(2, method.getStatus());
            
            int rowsAffected = ps.executeUpdate();
            ps.close();
            
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error adding payment method: " + e.getMessage());
            e.printStackTrace();
            return false;
        } finally {
            closeConnection();
        }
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

