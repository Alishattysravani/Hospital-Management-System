package controller;

import db.DBConnection;
import model.Doctor;
import java.sql.*;

public class DoctorController {
    public static boolean addDoctor(Doctor doctor) {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "INSERT INTO doctors (name, specialization, contact) VALUES (?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, doctor.getName());
            pst.setString(2, doctor.getSpecialization());
            pst.setString(3, doctor.getContact());
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}

