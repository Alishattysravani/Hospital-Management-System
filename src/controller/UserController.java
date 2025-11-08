package controller;

import db.DBConnection;
import model.User;
import model.Doctor;
import model.Receptionist;

import java.sql.*;

public class UserController {

    // Authenticate user and return userId if valid, else -1
    public static int authenticateUser(String username, String password) {
        int userId = -1;
        String query = "SELECT user_id FROM users WHERE username = ? AND password = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {

            pst.setString(1, username);
            pst.setString(2, password); // Hash in production

            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                userId = rs.getInt("user_id");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return userId;
    }

    // Get role by userId
    public static String getUserRole(int userId) {
        String role = null;
        String query = "SELECT role FROM users WHERE user_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {

            pst.setInt(1, userId);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                role = rs.getString("role");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return role;
    }

    // Add a new user to the system
    public static int addUser(User user) {
        int userId = -1;
        String query = "INSERT INTO users (username, password, role) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {

            pst.setString(1, user.getUsername());
            pst.setString(2, user.getPassword()); // Hash in production
            pst.setString(3, user.getRole());

            int affected = pst.executeUpdate();
            if (affected > 0) {
                ResultSet rs = pst.getGeneratedKeys();
                if (rs.next()) {
                    userId = rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return userId;
    }

    // Add doctor details
    public static boolean addDoctorDetails(Doctor doctor) {
        String query = "INSERT INTO doctors (user_id, name, specialization, contact) VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {

            pst.setInt(1, doctor.getUserId());
            pst.setString(2, doctor.getName());
            pst.setString(3, doctor.getSpecialization());
            pst.setString(4, doctor.getContact());

            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Add receptionist details
    public static boolean addReceptionistDetails(Receptionist rec) {
        String query = "INSERT INTO receptionists (user_id, name, contact) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {

            pst.setInt(1, rec.getUserId());
            pst.setString(2, rec.getName());
            pst.setString(3, rec.getContact());

            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Fetch doctor profile by userId
    public static Doctor getDoctorProfile(int userId) {
        Doctor doctor = null;
        String query = "SELECT d.name, d.specialization, d.contact " +
                       "FROM doctors d WHERE d.user_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {

            pst.setInt(1, userId);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                doctor = new Doctor(
                    userId,
                    rs.getString("name"),
                    rs.getString("specialization"),
                    rs.getString("contact")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return doctor;
    }
}
