package com.example.pet_shop_01.model;

import com.example.pet_shop_01.dto.EmployeeDTOSalary;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeModelSalary {

    private static final String URL = "jdbc:mysql://localhost:3306/pet_shop_01";
    private static final String USER = "root";
    private static final String PASSWORD = "mysql";

    private static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // Update salary record
    public static boolean update(EmployeeDTOSalary salary) throws SQLException {
        String sql = "UPDATE employee_salary SET employee_id = ?, basic_salary = ?, allowances = ?, deductions = ?, net_salary = ? WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, salary.getEmployeeId());
            stmt.setDouble(2, salary.getBasicSalary());
            stmt.setDouble(3, salary.getAllowances());
            stmt.setDouble(4, salary.getDeductions());
            stmt.setDouble(5, salary.getNetSalary());
            stmt.setInt(6, salary.getId());

            int affectedRows = stmt.executeUpdate();
            return affectedRows > 0;
        }
    }

    // Save new salary record
    public static boolean save(EmployeeDTOSalary salary) throws SQLException {
        String sql = "INSERT INTO employee_salary (employee_id, basic_salary, allowances, deductions, net_salary, payment_date) VALUES (?, ?, ?, ?, ?, NOW())";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, salary.getEmployeeId());
            stmt.setDouble(2, salary.getBasicSalary());
            stmt.setDouble(3, salary.getAllowances());
            stmt.setDouble(4, salary.getDeductions());
            stmt.setDouble(5, salary.getNetSalary());

            int affectedRows = stmt.executeUpdate();
            return affectedRows > 0;
        }
    }

    // Delete salary record
    public static boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM employee_salary WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            int affectedRows = stmt.executeUpdate();
            return affectedRows > 0;
        }
    }

    // Get all salary records
    public static List<EmployeeDTOSalary> getAll() throws SQLException {
        List<EmployeeDTOSalary> list = new ArrayList<>();
        String sql = "SELECT es.id, es.employee_id, e.name, es.basic_salary, es.allowances, es.deductions, es.net_salary, es.payment_date " +
                "FROM employee_salary es " +
                "JOIN employee e ON es.employee_id = e.employee_id " +
                "ORDER BY es.id DESC";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                EmployeeDTOSalary salary = new EmployeeDTOSalary(
                        rs.getInt("id"),
                        rs.getString("employee_id"),
                        rs.getString("name"),
                        rs.getDouble("basic_salary"),
                        rs.getDouble("allowances"),
                        rs.getDouble("deductions"),
                        rs.getDouble("net_salary"),
                        rs.getString("payment_date")
                );
                list.add(salary);
            }
        }
        return list;
    }
}
