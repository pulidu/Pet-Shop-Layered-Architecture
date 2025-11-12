package com.example.pet_shop_01.model;

import com.example.pet_shop_01.dto.PrescriptionDTO;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PrescriptionModel {
    private final Connection conn;

    public PrescriptionModel(Connection conn) {
        this.conn = conn;
    }

    public String generateNextPrescriptionId() throws SQLException {
        String sql = "SELECT prescription_id FROM prescriptions ORDER BY prescription_id DESC LIMIT 1";
        try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                String lastId = rs.getString("prescription_id");
                // lastId example: PresNo005
                int number = Integer.parseInt(lastId.substring(6)); // after "PresNo"
                number++;
                return String.format("PresNo%03d", number);
            } else {
                return "PresNo001";
            }
        }
    }

    public List<PrescriptionDTO> getAllPrescriptions() throws SQLException {
        List<PrescriptionDTO> list = new ArrayList<>();
        String sql = "SELECT * FROM prescriptions";
        try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                PrescriptionDTO p = new PrescriptionDTO(
                        rs.getString("prescription_id"),
                        rs.getString("pet_id"),
                        rs.getString("doctor_name"),
                        rs.getDate("prescription_date").toLocalDate(),
                        rs.getString("notes"),
                        rs.getTimestamp("created_at")
                );
                list.add(p);
            }
        }
        return list;
    }

    public boolean addPrescription(PrescriptionDTO p) throws SQLException {
        String sql = "INSERT INTO prescriptions (prescription_id, pet_id, doctor_name, prescription_date, notes) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getPrescriptionId());
            ps.setString(2, p.getPetId());
            ps.setString(3, p.getDoctorName());
            ps.setDate(4, Date.valueOf(p.getPrescriptionDate()));
            ps.setString(5, p.getNotes());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean updatePrescription(PrescriptionDTO p) throws SQLException {
        String sql = "UPDATE prescriptions SET pet_id = ?, doctor_name = ?, prescription_date = ?, notes = ? WHERE prescription_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getPetId());
            ps.setString(2, p.getDoctorName());
            ps.setDate(3, Date.valueOf(p.getPrescriptionDate()));
            ps.setString(4, p.getNotes());
            ps.setString(5, p.getPrescriptionId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean deletePrescription(String prescriptionId) throws SQLException {
        String sql = "DELETE FROM prescriptions WHERE prescription_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, prescriptionId);
            return ps.executeUpdate() > 0;
        }
    }

    public List<PrescriptionDTO> searchPrescriptions(String keyword) throws SQLException {
        List<PrescriptionDTO> list = new ArrayList<>();
        String sql = "SELECT * FROM prescriptions WHERE prescription_id LIKE ? OR pet_id LIKE ? OR doctor_name LIKE ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            String likeKeyword = "%" + keyword + "%";
            ps.setString(1, likeKeyword);
            ps.setString(2, likeKeyword);
            ps.setString(3, likeKeyword);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    PrescriptionDTO p = new PrescriptionDTO(
                            rs.getString("prescription_id"),
                            rs.getString("pet_id"),
                            rs.getString("doctor_name"),
                            rs.getDate("prescription_date").toLocalDate(),
                            rs.getString("notes"),
                            rs.getTimestamp("created_at")
                    );
                    list.add(p);
                }
            }
        }
        return list;
    }
}
