package com.example.pet_shop_01.model;

import com.example.pet_shop_01.db.DBConnection;
import com.example.pet_shop_01.dto.ItemDTO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ItemModel {

    // Save item to database
    public boolean saveItem(ItemDTO item) throws SQLException {
        String sql = "INSERT INTO item (item_id, item_name, quantity, price, created_at) VALUES (?, ?, ?, ?, NOW())";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setString(1, item.getItemId());
            stmt.setString(2, item.getItemName());
            stmt.setInt(3, item.getQuantity());
            stmt.setDouble(4, item.getPrice());

            return stmt.executeUpdate() > 0;
        }
    }

    // Update item in database
    public boolean updateItem(ItemDTO item) throws SQLException {
        String sql = "UPDATE item SET item_name = ?, quantity = ?, price = ? WHERE item_id = ?";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setString(1, item.getItemName());
            stmt.setInt(2, item.getQuantity());
            stmt.setDouble(3, item.getPrice());
            stmt.setString(4, item.getItemId());

            return stmt.executeUpdate() > 0;
        }
    }

    // Delete item from database
    public boolean deleteItem(String itemId) throws SQLException {
        String sql = "DELETE FROM item WHERE item_id = ?";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setString(1, itemId);
            return stmt.executeUpdate() > 0;
        }
    }

    // Get all items from database
    public List<ItemDTO> getAllItems() throws SQLException {
        List<ItemDTO> items = new ArrayList<>();
        String sql = "SELECT * FROM item";

        try (Connection connection = DBConnection.getConnection();
             Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                items.add(new ItemDTO(
                        rs.getString("item_id"),
                        rs.getString("item_name"),
                        rs.getInt("quantity"),
                        rs.getDouble("price"),
                        rs.getString("created_at")
                ));
            }
        }
        return items;
    }

    // Generate next item ID like I001, I002...
    public String generateNextItemId() throws SQLException {
        String sql = "SELECT item_id FROM item ORDER BY item_id DESC LIMIT 1";

        try (Connection connection = DBConnection.getConnection();
             Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next()) {
                String lastId = rs.getString(1); // e.g., I007
                int num = Integer.parseInt(lastId.substring(1)) + 1;
                return String.format("I%03d", num);
            } else {
                return "I001";
            }
        }
    }
}
