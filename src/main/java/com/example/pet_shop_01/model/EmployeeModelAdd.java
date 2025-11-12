package com.example.pet_shop_01.model;

import com.example.pet_shop_01.dto.EmployeeDTOAdd;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeModelAdd {
    private final String URL = "jdbc:mysql://localhost:3306/pet_shop_01";
    private final String USER = "root";
    private final String PASSWORD = "mysql";

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public List<EmployeeDTOAdd> getAllEmployees() {
        List<EmployeeDTOAdd> employees = new ArrayList<>();
        String sql = "SELECT * FROM employee ORDER BY employee_id";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                EmployeeDTOAdd emp = new EmployeeDTOAdd(
                        rs.getString("employee_id"),
                        rs.getString("nic"),
                        rs.getString("email"),
                        rs.getString("address"),
                        rs.getString("job_role"),
                        rs.getString("name"),
                        rs.getString("contact"),
                        rs.getString("gender"),
                        rs.getTimestamp("hire_date")
                );
                employees.add(emp);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return employees;
    }

    public boolean saveEmployee(EmployeeDTOAdd dto) {
        String sql = "INSERT INTO employee (employee_id, nic, email, address, job_role, name, contact, gender, hire_date) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, CURRENT_TIMESTAMP)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, dto.getEmployeeId());
            pstmt.setString(2, dto.getNic());
            pstmt.setString(3, dto.getEmail());
            pstmt.setString(4, dto.getAddress());
            pstmt.setString(5, dto.getJobRole());
            pstmt.setString(6, dto.getName());
            pstmt.setString(7, dto.getContact());
            pstmt.setString(8, dto.getGender());

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean updateEmployee(EmployeeDTOAdd dto) {
        String sql = "UPDATE employee SET nic = ?, email = ?, address = ?, job_role = ?, name = ?, contact = ?, gender = ? " +
                "WHERE employee_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, dto.getNic());
            pstmt.setString(2, dto.getEmail());
            pstmt.setString(3, dto.getAddress());
            pstmt.setString(4, dto.getJobRole());
            pstmt.setString(5, dto.getName());
            pstmt.setString(6, dto.getContact());
            pstmt.setString(7, dto.getGender());
            pstmt.setString(8, dto.getEmployeeId());

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteEmployee(String employeeId) {
        String sql = "DELETE FROM employee WHERE employee_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, employeeId);
            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<EmployeeDTOAdd> searchEmployee(String keyword) {
        List<EmployeeDTOAdd> employees = new ArrayList<>();
        String sql = "SELECT * FROM employee WHERE nic LIKE ? OR contact LIKE ? ORDER BY employee_id";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            String searchKeyword = "%" + keyword + "%";
            pstmt.setString(1, searchKeyword);
            pstmt.setString(2, searchKeyword);

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    EmployeeDTOAdd emp = new EmployeeDTOAdd(
                            rs.getString("employee_id"),
                            rs.getString("nic"),
                            rs.getString("email"),
                            rs.getString("address"),
                            rs.getString("job_role"),
                            rs.getString("name"),
                            rs.getString("contact"),
                            rs.getString("gender"),
                            rs.getTimestamp("hire_date")
                    );
                    employees.add(emp);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return employees;
    }

    public String generateNextEmployeeId() {
        String sql = "SELECT employee_id FROM employee ORDER BY employee_id DESC LIMIT 1";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next()) {
                String lastId = rs.getString("employee_id"); // e.g., "E005"
                int idNum = Integer.parseInt(lastId.substring(1));
                return String.format("E%03d", idNum + 1);
            } else {
                return "E001"; // no employee yet
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return "E001";
        }
    }
}
