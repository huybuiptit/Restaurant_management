package org.example.dao;

import org.example.model.Dish;
import org.example.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO for Dish operations
 */
public class DishDAO {
    
    private Connection connection;
    
    public DishDAO() {
    }
    
    /**
     * Get connection from DBConnection utility
     */
    private Connection getConnection() throws SQLException {
        return DBConnection.getInstance().getConnection();
    }
    
    /**
     * Search dishes by keyword in name
     * @param keyword Search keyword
     * @return List of dishes matching the keyword
     */
    public List<Dish> searchDish(String keyword) {
        List<Dish> dishes = new ArrayList<>();
        String sql = "SELECT * FROM tblDish WHERE name LIKE ? ORDER BY name";
        
        try {
            connection = getConnection();
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, "%" + keyword + "%");
            
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                Dish dish = new Dish();
                dish.setId(rs.getInt("id"));
                dish.setName(rs.getString("name"));
                dish.setPrice(rs.getFloat("price"));
                dish.setDescription(rs.getString("description"));
                dish.setImageUrl(rs.getString("imageUrl"));
                dishes.add(dish);
            }
            
            rs.close();
            ps.close();
            
        } catch (SQLException e) {
            System.err.println("Error searching dishes: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeConnection();
        }
        
        return dishes;
    }
    
    /**
     * Get all dishes
     * @return List of all dishes
     */
    public List<Dish> getAllDishes() {
        List<Dish> dishes = new ArrayList<>();
        String sql = "SELECT * FROM tblDish ORDER BY name";
        
        try {
            connection = getConnection();
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                Dish dish = new Dish();
                dish.setId(rs.getInt("id"));
                dish.setName(rs.getString("name"));
                dish.setPrice(rs.getFloat("price"));
                dish.setDescription(rs.getString("description"));
                dish.setImageUrl(rs.getString("imageUrl"));
                dishes.add(dish);
            }
            
            rs.close();
            stmt.close();
            
        } catch (SQLException e) {
            System.err.println("Error getting all dishes: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeConnection();
        }
        
        return dishes;
    }
    
    /**
     * Get dish by ID
     * @param id Dish ID
     * @return Dish object or null if not found
     */
    public Dish getDishById(int id) {
        Dish dish = null;
        String sql = "SELECT * FROM tblDish WHERE id = ?";
        
        try {
            connection = getConnection();
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, id);
            
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                dish = new Dish();
                dish.setId(rs.getInt("id"));
                dish.setName(rs.getString("name"));
                dish.setPrice(rs.getFloat("price"));
                dish.setDescription(rs.getString("description"));
                dish.setImageUrl(rs.getString("imageUrl"));
            }
            
            rs.close();
            ps.close();
            
        } catch (SQLException e) {
            System.err.println("Error getting dish by ID: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeConnection();
        }
        
        return dish;
    }
    
    /**
     * Add new dish
     * @param dish Dish to add
     * @return true if successful
     */
    public boolean addDish(Dish dish) {
        String sql = "INSERT INTO tblDish (name, price, description, imageUrl) VALUES (?, ?, ?, ?)";
        
        try {
            connection = getConnection();
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, dish.getName());
            ps.setFloat(2, dish.getPrice());
            ps.setString(3, dish.getDescription());
            ps.setString(4, dish.getImageUrl());
            
            int rowsAffected = ps.executeUpdate();
            ps.close();
            
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error adding dish: " + e.getMessage());
            e.printStackTrace();
            return false;
        } finally {
            closeConnection();
        }
    }
    
    /**
     * Update dish
     * @param dish Dish to update
     * @return true if successful
     */
    public boolean updateDish(Dish dish) {
        String sql = "UPDATE tblDish SET name = ?, price = ?, description = ?, imageUrl = ? WHERE id = ?";
        
        try {
            connection = getConnection();
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, dish.getName());
            ps.setFloat(2, dish.getPrice());
            ps.setString(3, dish.getDescription());
            ps.setString(4, dish.getImageUrl());
            ps.setInt(5, dish.getId());
            
            int rowsAffected = ps.executeUpdate();
            ps.close();
            
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error updating dish: " + e.getMessage());
            e.printStackTrace();
            return false;
        } finally {
            closeConnection();
        }
    }
    
    /**
     * Delete dish
     * @param id Dish ID to delete
     * @return true if successful
     */
    public boolean deleteDish(int id) {
        String sql = "DELETE FROM tblDish WHERE id = ?";
        
        try {
            connection = getConnection();
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, id);
            
            int rowsAffected = ps.executeUpdate();
            ps.close();
            
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error deleting dish: " + e.getMessage());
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

