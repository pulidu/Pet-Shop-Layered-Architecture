package com.example.pet_shop_01.model;

import com.example.pet_shop_01.db.DBConnection;
import com.example.pet_shop_01.dto.ReceivedDTO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReceivedModel {

    public static String generateOrderId() throws SQLException {
        String sql = "SELECT order_id FROM received ORDER BY order_id DESC LIMIT 1";
        try (Connection con = DBConnection.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next()) {
                String lastId = rs.getString("order_id").replace("O", "");
                int newId = Integer.parseInt(lastId) + 1;
                return String.format("O%03d", newId);
            } else {
                return "O001";
            }
        }
    }

    public static boolean save(ReceivedDTO dto) throws SQLException {
        Connection con = DBConnection.getConnection();
        String insertSql = "INSERT INTO received (order_id, customer_id, iteam_id, quantity, total_price) VALUES (?, ?, ?, ?, ?)";
        String updateItemSql = "UPDATE item SET quantity = quantity - ? WHERE item_id = ? AND quantity >= ?";

        try {
            con.setAutoCommit(false);

            // Update item quantity
            try (PreparedStatement updateStmt = con.prepareStatement(updateItemSql)) {
                updateStmt.setInt(1, dto.getQuantity());
                updateStmt.setString(2, dto.getIteamId());
                updateStmt.setInt(3, dto.getQuantity());

                int updated = updateStmt.executeUpdate();
                if (updated == 0) {
                    con.rollback();
                    throw new SQLException("Insufficient item quantity or invalid item ID.");
                }
            }

            // Insert order
            try (PreparedStatement insertStmt = con.prepareStatement(insertSql)) {
                insertStmt.setString(1, dto.getOrderId());
                insertStmt.setString(2, dto.getCustomerId());
                insertStmt.setString(3, dto.getIteamId());
                insertStmt.setInt(4, dto.getQuantity());
                insertStmt.setDouble(5, dto.getTotalPrice());

                if (insertStmt.executeUpdate() == 0) {
                    con.rollback();
                    return false;
                }
            }

            con.commit();
            return true;

        } catch (SQLException e) {
            con.rollback();
            throw e;
        } finally {
            con.setAutoCommit(true);
        }
    }

    public static List<ReceivedDTO> getAllOrders() throws SQLException {
        List<ReceivedDTO> list = new ArrayList<>();
        String sql = "SELECT * FROM received";

        try (Connection con = DBConnection.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new ReceivedDTO(
                        rs.getString("order_id"),
                        rs.getString("customer_id"),
                        rs.getString("iteam_id"),
                        rs.getInt("quantity"),
                        rs.getDouble("total_price"),
                        rs.getString("order_date")
                ));
            }
        }
        return list;
    }
}
