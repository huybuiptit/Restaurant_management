package org.example.dao;

import org.example.model.Table;
import org.example.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO for Table operations
 */
public class TableDAO {
    
    private Connection connection;
    
    public TableDAO() {
    }
    
    /**
     * Get connection from DBConnection utility
     */
    private Connection getConnection() throws SQLException {
        return DBConnection.getInstance().getConnection();
    }
    
    /**
     * Search tables by name/description
     * @param keyword Search keyword
     * @return List of tables matching the keyword
     */
    public List<Table> searchTableByName(String keyword) {
        List<Table> tables = new ArrayList<>();
        String sql = "SELECT * FROM tblTable WHERE description LIKE ? ORDER BY description";
        
        try {
            connection = getConnection();
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, "%" + keyword + "%");
            
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                Table table = extractTableFromResultSet(rs);
                tables.add(table);
            }
            
            rs.close();
            ps.close();
            
        } catch (SQLException e) {
            System.err.println("Error searching tables: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeConnection();
        }
        
        return tables;
    }
    
    /**
     * Get all tables
     * @return List of all tables
     */
    public List<Table> getAllTables() {
        List<Table> tables = new ArrayList<>();
        String sql = "SELECT * FROM tblTable ORDER BY description";
        
        try {
            connection = getConnection();
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                Table table = extractTableFromResultSet(rs);
                tables.add(table);
            }
            
            rs.close();
            stmt.close();
            
        } catch (SQLException e) {
            System.err.println("Error getting all tables: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeConnection();
        }
        
        return tables;
    }
    
    /**
     * Get table by ID
     * @param id Table ID
     * @return Table object or null if not found
     */
    public Table getTableById(int id) {
        Table table = null;
        String sql = "SELECT * FROM tblTable WHERE id = ?";
        
        try {
            connection = getConnection();
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, id);
            
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                table = extractTableFromResultSet(rs);
            }
            
            rs.close();
            ps.close();
            
        } catch (SQLException e) {
            System.err.println("Error getting table by ID: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeConnection();
        }
        
        return table;
    }
    
    /**
     * Update table status
     * @param tableId Table ID
     * @param status New status
     * @return true if successful
     */
    public boolean updateTableStatus(int tableId, String status) {
        String sql = "UPDATE tblTable SET status = ? WHERE id = ?";
        
        try {
            connection = getConnection();
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, status);
            ps.setInt(2, tableId);
            
            int rowsAffected = ps.executeUpdate();
            ps.close();
            
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error updating table status: " + e.getMessage());
            e.printStackTrace();
            return false;
        } finally {
            closeConnection();
        }
    }
    
    /**
     * Extract Table object from ResultSet
     */
    private Table extractTableFromResultSet(ResultSet rs) throws SQLException {
        Table table = new Table();
        table.setId(rs.getInt("id"));
        table.setDescription(rs.getString("description"));
        table.setAmountSeat(rs.getInt("amountSeat"));
        table.setStatus(rs.getString("status"));
        return table;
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

