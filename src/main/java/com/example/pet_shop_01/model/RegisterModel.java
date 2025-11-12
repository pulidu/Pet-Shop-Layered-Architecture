package com.example.pet_shop_01.model;


import com.example.pet_shop_01.db.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class RegisterModel {
    public static boolean registerUser(String username, String password) {
        try{
            Connection con = DBConnection.getConnection();
            String checksql="SELECT id FROM users WHERE username=?";
            PreparedStatement checkstmt=con.prepareStatement(checksql);
            checkstmt.setString(1,username);
            ResultSet rs = checkstmt.executeQuery();

            if (rs.next()){
                return false;
            }

            String insertsql="INSERT INTO users (username,password) VALUES (?,?)";
            PreparedStatement insertstmt = con.prepareStatement(insertsql);
            insertstmt.setString(1,username);
            insertstmt.setString(2,password);

            int rowsInserted = insertstmt.executeUpdate();
            return rowsInserted > 0;

        }catch(Exception e){
            e.printStackTrace();
            return false;
        }
    }

}
