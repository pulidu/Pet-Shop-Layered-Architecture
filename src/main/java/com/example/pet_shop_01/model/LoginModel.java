package com.example.pet_shop_01.model;

import com.example.pet_shop_01.db.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginModel {
    public static boolean validatelogin(String username, String password) {
        try {
            Connection conn = DBConnection.getConnection();

            // Ensure correct table and column names
            String sql = "SELECT * FROM user WHERE user_name = ? AND password = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, username);
            stmt.setString(2, password);

            ResultSet rs = stmt.executeQuery();
            return rs.next();  // returns true if a matching record is found
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
