package com.example.pet_shop_01.model;

import com.example.pet_shop_01.db.DBConnection;
import com.example.pet_shop_01.dto.EmployeeDTOHome;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class EmployeeModelHome {


    public static List<EmployeeDTOHome> getAllEmployees() {
        List<EmployeeDTOHome> list = new ArrayList<>();
        String sql = "SELECT employee_id, name FROM employee";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                list.add(new EmployeeDTOHome(
                        rs.getString("employee_id"),
                        rs.getString("name"),
                        false // initially not marked present
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }


    public static int getTotalEmployees() {
        String sql = "SELECT COUNT(*) FROM employee";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }
}
