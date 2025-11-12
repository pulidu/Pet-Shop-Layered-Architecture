package com.example.pet_shop_01.model;

import com.example.pet_shop_01.db.DBConnection;
import com.example.pet_shop_01.dto.SupplierDTOAdd;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SupplierModelAdd {

    // Generate next supplier ID like S001, S002, etc.
    public static String generateNextSupplierId() throws SQLException {
        String sql = "SELECT supplier_id FROM suppliers ORDER BY supplier_id DESC LIMIT 1";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                String lastId = rs.getString("supplier_id"); // e.g. "S005"
                int num = Integer.parseInt(lastId.substring(1)); // get 5
                num++; // next number
                return String.format("S%03d", num); // e.g. "S006"
            } else {
                // If no data, start with S001
                return "S001";
            }
        }
    }

    // Add new supplier
    public static boolean addSupplier(SupplierDTOAdd supplier) throws SQLException {
        String newId = generateNextSupplierId();

        String sql = "INSERT INTO suppliers (supplier_id, category, supplier_name, contact_person, phone_number, email, address) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, newId);
            ps.setString(2, supplier.getCategory());
            ps.setString(3, supplier.getSupplierName());
            ps.setString(4, supplier.getContactPerson());
            ps.setString(5, supplier.getPhoneNumber());
            ps.setString(6, supplier.getEmail());
            ps.setString(7, supplier.getAddress());

            int affectedRows = ps.executeUpdate();
            return affectedRows > 0;
        }
    }

    // Update supplier
    public static boolean updateSupplier(SupplierDTOAdd supplier) throws SQLException {
        String sql = "UPDATE suppliers SET category=?, supplier_name=?, contact_person=?, phone_number=?, email=?, address=? WHERE supplier_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, supplier.getCategory());
            ps.setString(2, supplier.getSupplierName());
            ps.setString(3, supplier.getContactPerson());
            ps.setString(4, supplier.getPhoneNumber());
            ps.setString(5, supplier.getEmail());
            ps.setString(6, supplier.getAddress());
            ps.setString(7, supplier.getSupplierId());

            int affectedRows = ps.executeUpdate();
            return affectedRows > 0;
        }
    }

    // Delete supplier by ID
    public static boolean deleteSupplier(String supplierId) throws SQLException {
        String sql = "DELETE FROM suppliers WHERE supplier_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, supplierId);
            int affectedRows = ps.executeUpdate();
            return affectedRows > 0;
        }
    }

    // Get all suppliers
    public static List<SupplierDTOAdd> getAllSuppliers() throws SQLException {
        List<SupplierDTOAdd> list = new ArrayList<>();

        String sql = "SELECT * FROM suppliers ORDER BY supplier_id";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                SupplierDTOAdd supplier = new SupplierDTOAdd(
                        rs.getString("supplier_id"),
                        rs.getString("category"),
                        rs.getString("supplier_name"),
                        rs.getString("contact_person"),
                        rs.getString("phone_number"),
                        rs.getString("email"),
                        rs.getString("address")
                );
                list.add(supplier);
            }
        }

        return list;
    }

    // Search suppliers by keyword (in supplier_name, category, contact_person)
    public static List<SupplierDTOAdd> searchSuppliers(String keyword) throws SQLException {
        List<SupplierDTOAdd> list = new ArrayList<>();
        String sql = "SELECT * FROM suppliers WHERE supplier_name LIKE ? OR category LIKE ? OR contact_person LIKE ? ORDER BY supplier_id";

        String likeKeyword = "%" + keyword + "%";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, likeKeyword);
            ps.setString(2, likeKeyword);
            ps.setString(3, likeKeyword);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    SupplierDTOAdd supplier = new SupplierDTOAdd(
                            rs.getString("supplier_id"),
                            rs.getString("category"),
                            rs.getString("supplier_name"),
                            rs.getString("contact_person"),
                            rs.getString("phone_number"),
                            rs.getString("email"),
                            rs.getString("address")
                    );
                    list.add(supplier);
                }
            }
        }
        return list;
    }
}
