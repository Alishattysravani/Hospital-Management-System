package controller;

import db.DBConnection;
import model.Patient;
import java.sql.*;

public class PatientController {
    public static boolean addPatient(Patient patient) {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "INSERT INTO patients (name, age, gender, contact, address) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, patient.getName());
            pst.setInt(2, patient.getAge());
            pst.setString(3, patient.getGender());
            pst.setString(4, patient.getContact());
            pst.setString(5, patient.getAddress());
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
