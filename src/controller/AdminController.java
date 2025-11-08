package controller;

import db.DBConnection;
import model.Admin;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class AdminController {
    public static boolean addAdmin(Admin admin) {
        String sql = "INSERT INTO users (username, password, role) VALUES (?, ?, 'Admin')";
        
        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
             
            pst.setString(1, admin.getUsername());
            pst.setString(2, admin.getPassword());
            
            int rowsAffected = pst.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.err.println("Error adding admin: " + e.getMessage());
            return false;
        }
    }
}
