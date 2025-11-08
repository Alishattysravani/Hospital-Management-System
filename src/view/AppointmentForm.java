package view;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class AppointmentForm extends JFrame {

public AppointmentForm() {
    setTitle("Manage Appointments");
    setSize(500, 350);
    setLocationRelativeTo(null);
    setDefaultCloseOperation(DISPOSE_ON_CLOSE);

    GroupLayout layout = new GroupLayout(getContentPane());
    getContentPane().setLayout(layout);

    JLabel patientIdLabel = new JLabel("Patient ID:");
    JTextField patientIdField = new JTextField();

    JLabel doctorIdLabel = new JLabel("Doctor ID:");
    JTextField doctorIdField = new JTextField();

    JLabel dateLabel = new JLabel("Date (YYYY-MM-DD):");
    JTextField dateField = new JTextField();

    JLabel timeLabel = new JLabel("Time (HH:MM):");
    JTextField timeField = new JTextField();

    JLabel notesLabel = new JLabel("Notes:");
    JTextArea notesArea = new JTextArea(5, 20);
    JScrollPane notesScroll = new JScrollPane(notesArea);

    JButton saveButton = new JButton("Save Appointment");

    layout.setHorizontalGroup(
        layout.createSequentialGroup()
            .addGap(20)
            .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addComponent(patientIdLabel)
                .addComponent(doctorIdLabel)
                .addComponent(dateLabel)
                .addComponent(timeLabel)
                .addComponent(notesLabel)
                .addComponent(saveButton))
            .addGap(20)
            .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addComponent(patientIdField)
                .addComponent(doctorIdField)
                .addComponent(dateField)
                .addComponent(timeField)
                .addComponent(notesScroll, GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE))
            .addGap(20)
    );

    layout.setVerticalGroup(
        layout.createSequentialGroup()
            .addGap(20)
            .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                .addComponent(patientIdLabel)
                .addComponent(patientIdField))
            .addGap(10)
            .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                .addComponent(doctorIdLabel)
                .addComponent(doctorIdField))
            .addGap(10)
            .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                .addComponent(dateLabel)
                .addComponent(dateField))
            .addGap(10)
            .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                .addComponent(timeLabel)
                .addComponent(timeField))
            .addGap(10)
            .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addComponent(notesLabel)
                .addComponent(notesScroll))
            .addGap(20)
            .addComponent(saveButton)
            .addGap(20)
    );

    saveButton.addActionListener(e -> {
        String patientId = patientIdField.getText().trim();
        String doctorId = doctorIdField.getText().trim();
        String date = dateField.getText().trim();
        String time = timeField.getText().trim();
        String notes = notesArea.getText().trim();

        if (patientId.isEmpty() || doctorId.isEmpty() || date.isEmpty() || time.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields.");
        } else {
            if (saveAppointment(patientId, doctorId, date, time, notes)) {
                JOptionPane.showMessageDialog(this, "Appointment saved successfully.");
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to save appointment.");
            }
        }
    });

    setVisible(true);
}

private boolean saveAppointment(String patientId, String doctorId, String date, String time, String notes) {
    String url = "jdbc:mysql://localhost:3306/hospital_db";
    String username = "root";
    String password = "rootpassword";

    String insertQuery = "INSERT INTO appointments (patient_id, doctor_id, date, time, notes) VALUES (?, ?, ?, ?, ?)";

    try (Connection conn = DriverManager.getConnection(url, username, password);
         PreparedStatement stmt = conn.prepareStatement(insertQuery)) {

        stmt.setInt(1, Integer.parseInt(patientId));
        stmt.setInt(2, Integer.parseInt(doctorId));
        stmt.setDate(3, Date.valueOf(date));
        stmt.setTime(4, Time.valueOf(time + ":00"));
        stmt.setString(5, notes);

        return stmt.executeUpdate() > 0;

    } catch (Exception ex) {
        ex.printStackTrace();
        return false;
    }
}

public static void main(String[] args) {
    new AppointmentForm();
}


}