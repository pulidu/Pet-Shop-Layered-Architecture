package com.example.pet_shop_01.model;

import com.example.pet_shop_01.db.DBConnection;
import com.example.pet_shop_01.dto.CustomerDTO;

import java.sql.*;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;

public class CustomerModel {

    public static String generateNextCustomerId() throws SQLException {
        Connection connection = DBConnection.getConnection();
        String sql = "SELECT Id FROM Customer ORDER BY Id DESC LIMIT 1";

        Statement stmt = connection.createStatement();
        ResultSet rs = stmt.executeQuery(sql);

        if (rs.next()) {
            String lastId = rs.getString("Id"); // e.g., C005
            int numericPart = Integer.parseInt(lastId.substring(1));
            int nextId = numericPart + 1;
            return String.format("C%03d", nextId);
        } else {
            return "C001";
        }
    }

    public static boolean saveCustomer(CustomerDTO customer) throws SQLException {
        Connection connection = DBConnection.getConnection();
        String sql = "INSERT INTO Customer (Id, Name, Email, Phone, Address, NIC) VALUES (?, ?, ?, ?, ?, ?)";

        String newId = generateNextCustomerId();

        PreparedStatement stmt = connection.prepareStatement(sql);
        stmt.setString(1, newId);
        stmt.setString(2, customer.getName());
        stmt.setString(3, customer.getEmail());
        stmt.setString(4, customer.getPhone());
        stmt.setString(5, customer.getAddress());
        stmt.setString(6, customer.getNic());

        return stmt.executeUpdate() > 0;
    }

    public static boolean updateCustomer(CustomerDTO customer) throws SQLException {
        Connection connection = DBConnection.getConnection();
        String sql = "UPDATE Customer SET Name=?, Email=?, Phone=?, Address=?, NIC=? WHERE Id=?";

        PreparedStatement stmt = connection.prepareStatement(sql);
        stmt.setString(1, customer.getName());
        stmt.setString(2, customer.getEmail());
        stmt.setString(3, customer.getPhone());
        stmt.setString(4, customer.getAddress());
        stmt.setString(5, customer.getNic());
        stmt.setString(6, customer.getId());

        return stmt.executeUpdate() > 0;
    }

    public static boolean deleteCustomer(String id) throws SQLException {
        Connection connection = DBConnection.getConnection();
        String sql = "DELETE FROM Customer WHERE Id=?";

        PreparedStatement stmt = connection.prepareStatement(sql);
        stmt.setString(1, id);

        return stmt.executeUpdate() > 0;
    }

    public static List<CustomerDTO> getAllCustomers() throws SQLException {
        Connection connection = DBConnection.getConnection();
        String sql = "SELECT * FROM Customer";

        Statement stmt = connection.createStatement();
        ResultSet rs = stmt.executeQuery(sql);

        List<CustomerDTO> customerList = new ArrayList<>();
        while (rs.next()) {
            LocalDateTime createdTime = rs.getTimestamp("DateCreated")
                    .toInstant()
                    .atZone(ZoneId.systemDefault())
                    .toLocalDateTime();

            CustomerDTO customer = new CustomerDTO(
                    rs.getString("Id"),
                    rs.getString("Name"),
                    rs.getString("Email"),
                    rs.getString("Phone"),
                    rs.getString("Address"),
                    rs.getString("NIC"),
                    createdTime
            );
            customerList.add(customer);
        }
        return customerList;
    }
}