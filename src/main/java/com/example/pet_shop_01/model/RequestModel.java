package com.example.pet_shop_01.model;

import com.example.pet_shop_01.db.DBConnection;
import com.example.pet_shop_01.dto.RequestDTO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class RequestModel {

    public static String generateNextOrderId() throws SQLException {
        Connection con = DBConnection.getConnection();
        String sql = "SELECT order_id FROM request ORDER BY order_id DESC LIMIT 1";
        ResultSet rs = con.prepareStatement(sql).executeQuery();

        if (rs.next()) {
            String lastId = rs.getString(1); // e.g., "O005"
            int num = Integer.parseInt(lastId.substring(1)) + 1;
            return String.format("O%03d", num);
        } else {
            return "O001";
        }
    }

    public static boolean placeOrder(RequestDTO dto) throws SQLException {
        Connection conn = DBConnection.getConnection();

        String sql = "INSERT INTO request (order_id, order_datetime, delivery_date, category, supplier_id, supplier_name, quantity) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, dto.getOrderId());
        ps.setString(2, dto.getOrderDateTime());
        ps.setString(3, dto.getDeliveryDate());
        ps.setString(4, dto.getCategory());
        ps.setString(5, dto.getSupplierId());
        ps.setString(6, dto.getSupplierName());
        ps.setInt(7, dto.getQuantity());

        return ps.executeUpdate() > 0;
    }
}
