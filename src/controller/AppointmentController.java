package controller;

import db.DBConnection;
import model.Appointment;
import java.sql.*;

public class AppointmentController {
    public static boolean addAppointment(Appointment appointment) {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "INSERT INTO appointments (patient_id, doctor_id, date, time, notes) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, appointment.getPatientId());
            pst.setInt(2, appointment.getDoctorId());
            pst.setDate(3, appointment.getDate());
            pst.setTime(4, appointment.getTime());
            pst.setString(5, appointment.getNotes());
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}

