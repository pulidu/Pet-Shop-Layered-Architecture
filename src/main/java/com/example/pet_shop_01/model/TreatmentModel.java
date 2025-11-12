package com.example.pet_shop_01.model;

import com.example.pet_shop_01.db.DBConnection;
import com.example.pet_shop_01.dto.TreatmentDTO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TreatmentModel {

    public static List<TreatmentDTO> getAll() throws SQLException {
        String sql = "SELECT * FROM treatment ORDER BY treatment_id";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            List<TreatmentDTO> list = new ArrayList<>();
            while (rs.next()) {
                TreatmentDTO dto = new TreatmentDTO(
                        rs.getString("treatment_id"),
                        rs.getString("pet_id"),
                        rs.getString("treatment_type"),
                        rs.getString("description"),
                        rs.getString("veterinarian_name"),
                        rs.getTimestamp("date_created")
                );
                list.add(dto);
            }
            return list;
        }
    }

    public static boolean save(TreatmentDTO dto) throws SQLException {
        String sql = "INSERT INTO treatment(treatment_id, pet_id, treatment_type, description, veterinarian_name, date_created) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, dto.getTreatmentId());
            pstmt.setString(2, dto.getPetId());
            pstmt.setString(3, dto.getTreatmentType());
            pstmt.setString(4, dto.getDescription());
            pstmt.setString(5, dto.getVeterinarianName());
            pstmt.setTimestamp(6, dto.getDateCreated());

            return pstmt.executeUpdate() > 0;
        }
    }

    public static boolean update(TreatmentDTO dto) throws SQLException {
        String sql = "UPDATE treatment SET pet_id=?, treatment_type=?, description=?, veterinarian_name=?, date_created=? WHERE treatment_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, dto.getPetId());
            pstmt.setString(2, dto.getTreatmentType());
            pstmt.setString(3, dto.getDescription());
            pstmt.setString(4, dto.getVeterinarianName());
            pstmt.setTimestamp(5, dto.getDateCreated());
            pstmt.setString(6, dto.getTreatmentId());

            return pstmt.executeUpdate() > 0;
        }
    }

    public static boolean delete(String treatmentId) throws SQLException {
        String sql = "DELETE FROM treatment WHERE treatment_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, treatmentId);
            return pstmt.executeUpdate() > 0;
        }
    }

    public static TreatmentDTO search(String treatmentId) throws SQLException {
        String sql = "SELECT * FROM treatment WHERE treatment_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, treatmentId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return new TreatmentDTO(
                            rs.getString("treatment_id"),
                            rs.getString("pet_id"),
                            rs.getString("treatment_type"),
                            rs.getString("description"),
                            rs.getString("veterinarian_name"),
                            rs.getTimestamp("date_created")
                    );
                }
            }
        }
        return null;
    }

    public static String generateNextTreatmentId() throws SQLException {
        String sql = "SELECT treatment_id FROM treatment ORDER BY treatment_id DESC LIMIT 1";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next()) {
                String lastId = rs.getString("treatment_id"); // e.g. T005
                int numericPart = Integer.parseInt(lastId.substring(1)); // 5
                int nextId = numericPart + 1;
                return String.format("T%03d", nextId);
            } else {
                return "T001";
            }
        }
    }
}
