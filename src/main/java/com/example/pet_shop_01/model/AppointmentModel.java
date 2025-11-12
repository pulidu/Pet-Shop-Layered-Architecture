package com.example.pet_shop_01.model;

import com.example.pet_shop_01.db.DBConnection;
import com.example.pet_shop_01.dto.AppointmentDTO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AppointmentModel {

    public static boolean save(AppointmentDTO dto) throws SQLException {
        String sql = "INSERT INTO appointment VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, dto.getAppointmentId());
            ps.setString(2, dto.getCustomerId());
            ps.setString(3, dto.getPetId());
            ps.setString(4, dto.getCategory());
            ps.setString(5, dto.getTime());
            ps.setDate(6, Date.valueOf(dto.getDate()));

            return ps.executeUpdate() > 0;
        }
    }

    public static boolean update(AppointmentDTO dto) throws SQLException {
        String sql = "UPDATE appointment SET customer_id=?, pet_id=?, category=?, time=?, date=? WHERE appointment_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, dto.getCustomerId());
            ps.setString(2, dto.getPetId());
            ps.setString(3, dto.getCategory());
            ps.setString(4, dto.getTime());
            ps.setDate(5, Date.valueOf(dto.getDate()));
            ps.setString(6, dto.getAppointmentId());

            return ps.executeUpdate() > 0;
        }
    }

    public static boolean delete(String id) throws SQLException {
        String sql = "DELETE FROM appointment WHERE appointment_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    public static AppointmentDTO search(String id) throws SQLException {
        String sql = "SELECT * FROM appointment WHERE appointment_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new AppointmentDTO(
                        rs.getString("appointment_id"),
                        rs.getString("customer_id"),
                        rs.getString("pet_id"),
                        rs.getString("category"),
                        rs.getString("time"),
                        rs.getDate("date").toString()
                );
            }
            return null;
        }
    }

    public static List<AppointmentDTO> getAll() throws SQLException {
        String sql = "SELECT * FROM appointment";
        List<AppointmentDTO> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new AppointmentDTO(
                        rs.getString("appointment_id"),
                        rs.getString("customer_id"),
                        rs.getString("pet_id"),
                        rs.getString("category"),
                        rs.getString("time"),
                        rs.getDate("date").toString()
                ));
            }
        }
        return list;
    }

    public static String generateNextId() throws SQLException {
        String sql = "SELECT appointment_id FROM appointment ORDER BY appointment_id DESC LIMIT 1";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) {
                int id = Integer.parseInt(rs.getString(1).substring(1)) + 1;
                return String.format("A%03d", id);
            }
            return "A001";
        }
    }
}
