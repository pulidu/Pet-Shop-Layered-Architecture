package com.example.pet_shop_01.model;

import com.example.pet_shop_01.dto.PetDTO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PetModel {
    private final String URL = "jdbc:mysql://localhost:3306/pet_shop_01";
    private final String USER = "root";
    private final String PASSWORD = "mysql";

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // Generate next PetId in format P001, P002, ...
    private String generateNextPetId() throws SQLException {
        String sql = "SELECT PetId FROM Pet ORDER BY PetId DESC LIMIT 1";
        try (Connection con = getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                String lastId = rs.getString("PetId");
                int num = Integer.parseInt(lastId.substring(1));  // skip 'P'
                return String.format("P%03d", num + 1);
            }
            return "P001";  // If table empty
        }
    }

    // Save pet and assign new PetId
    public boolean savePet(PetDTO pet) throws SQLException {
        String newId = generateNextPetId();
        String sql = "INSERT INTO Pet (PetId, Name, Breed, Age, CustomerId) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, newId);
            ps.setString(2, pet.getName());
            ps.setString(3, pet.getBreed());
            ps.setInt(4, pet.getAge());
            ps.setString(5, pet.getCustomerId());

            int affectedRows = ps.executeUpdate();
            if (affectedRows > 0) {
                pet.setPetId(newId);  // update petId in DTO
                return true;
            } else {
                return false;
            }
        }
    }

    public boolean updatePet(PetDTO pet) throws SQLException {
        String sql = "UPDATE Pet SET Name=?, Breed=?, Age=?, CustomerId=? WHERE PetId=?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, pet.getName());
            ps.setString(2, pet.getBreed());
            ps.setInt(3, pet.getAge());
            ps.setString(4, pet.getCustomerId());
            ps.setString(5, pet.getPetId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean deletePet(String petId) throws SQLException {
        String sql = "DELETE FROM Pet WHERE PetId=?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, petId);
            return ps.executeUpdate() > 0;
        }
    }

    public List<PetDTO> getAllPets() throws SQLException {
        String sql = "SELECT * FROM Pet ORDER BY PetId";
        List<PetDTO> list = new ArrayList<>();
        try (Connection con = getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new PetDTO(
                        rs.getString("PetId"),
                        rs.getString("Name"),
                        rs.getString("Breed"),
                        rs.getInt("Age"),
                        rs.getString("CustomerId")
                ));
            }
        }
        return list;
    }

    public List<PetDTO> searchPets(String keyword) throws SQLException {
        String sql = "SELECT * FROM Pet WHERE PetId LIKE ? OR Name LIKE ? OR Breed LIKE ? OR CustomerId LIKE ?";
        List<PetDTO> list = new ArrayList<>();
        String key = "%" + keyword + "%";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            for (int i = 1; i <= 4; i++) {
                ps.setString(i, key);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new PetDTO(
                            rs.getString("PetId"),
                            rs.getString("Name"),
                            rs.getString("Breed"),
                            rs.getInt("Age"),
                            rs.getString("CustomerId")
                    ));
                }
            }
        }
        return list;
    }
}
