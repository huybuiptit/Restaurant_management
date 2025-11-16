package org.example.dao;

import org.example.model.User;
import org.example.util.DBConnection;

import java.sql.*;

/**
 * DAO for User authentication operations
 */
public class UserDAO {
    
    private Connection connection;
    
    public UserDAO() {
    }
    
    /**
     * Get connection from DBConnection utility
     */
    private Connection getConnection() throws SQLException {
        return DBConnection.getInstance().getConnection();
    }
    
    /**
     * Authenticate user login
     * @param username Username
     * @param password Password
     * @param userType "CUSTOMER" or "STAFF"
     * @return User object if authentication successful, null otherwise
     */
    public User authenticateUser(String username, String password, String userType) {
        User user = null;
        
        String sql = "SELECT u.*, " +
                    "CASE " +
                    "    WHEN EXISTS(SELECT 1 FROM tblCustomer c WHERE c.userId = u.id) THEN 'CUSTOMER' " +
                    "    WHEN EXISTS(SELECT 1 FROM tblStaff s WHERE s.userId = u.id) THEN 'STAFF' " +
                    "    ELSE 'UNKNOWN' " +
                    "END as userType " +
                    "FROM tblUser u " +
                    "WHERE u.username = ? AND u.password = ?";
        
        try {
            connection = getConnection();
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);
            
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                String dbUserType = rs.getString("userType");
                
                // Check if user type matches
                if (dbUserType.equals(userType)) {
                    user = new User();
                    user.setId(rs.getInt("id"));
                    user.setName(rs.getString("name"));
                    user.setEmail(rs.getString("email"));
                    user.setPhoneNumber(rs.getString("phoneNumber"));
                    user.setUsername(rs.getString("username"));
                    user.setUserType(dbUserType);
                    // Don't set password for security
                }
            }
            
            rs.close();
            ps.close();
            
        } catch (SQLException e) {
            System.err.println("Error authenticating user: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeConnection();
        }
        
        return user;
    }
    
    /**
     * Get user by ID
     * @param userId User ID
     * @return User object or null if not found
     */
    public User getUserById(int userId) {
        User user = null;
        
        String sql = "SELECT u.*, " +
                    "CASE " +
                    "    WHEN EXISTS(SELECT 1 FROM tblCustomer c WHERE c.userId = u.id) THEN 'CUSTOMER' " +
                    "    WHEN EXISTS(SELECT 1 FROM tblStaff s WHERE s.userId = u.id) THEN 'STAFF' " +
                    "    ELSE 'UNKNOWN' " +
                    "END as userType " +
                    "FROM tblUser u WHERE u.id = ?";
        
        try {
            connection = getConnection();
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, userId);
            
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                user = new User();
                user.setId(rs.getInt("id"));
                user.setName(rs.getString("name"));
                user.setEmail(rs.getString("email"));
                user.setPhoneNumber(rs.getString("phoneNumber"));
                user.setUsername(rs.getString("username"));
                user.setUserType(rs.getString("userType"));
            }
            
            rs.close();
            ps.close();
            
        } catch (SQLException e) {
            System.err.println("Error getting user by ID: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeConnection();
        }
        
        return user;
    }
    
    /**
     * Check if username exists
     * @param username Username to check
     * @return true if exists
     */
    public boolean usernameExists(String username) {
        String sql = "SELECT COUNT(*) FROM tblUser WHERE username = ?";
        
        try {
            connection = getConnection();
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, username);
            
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                int count = rs.getInt(1);
                rs.close();
                ps.close();
                return count > 0;
            }
            
            rs.close();
            ps.close();
            
        } catch (SQLException e) {
            System.err.println("Error checking username: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeConnection();
        }
        
        return false;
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

