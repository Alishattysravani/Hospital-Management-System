package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class PatientReportForm extends JFrame {
    private JTextField patientIdField;
    private JTable reportTable;
    private DefaultTableModel tableModel;
    private JButton deleteButton;

    public PatientReportForm() {
        setTitle("Patient Report");
        setSize(800, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel();
        topPanel.setLayout(new GridLayout(2, 2, 10, 10));

        JLabel patientIdLabel = new JLabel("Enter Patient ID:");
        patientIdField = new JTextField();

        JButton generateReportButton = new JButton("Generate Report");
        generateReportButton.addActionListener(e -> generateReport());

        topPanel.add(patientIdLabel);
        topPanel.add(patientIdField);
        topPanel.add(generateReportButton);

        add(topPanel, BorderLayout.NORTH);

        // Add appointment_id (hidden), Patient Name, and other fields
        tableModel = new DefaultTableModel(
                new Object[]{"Appointment ID", "Patient Name", "Appointment Date", "Appointment Time", "Doctor", "Amount Paid", "Payment Date", "Payment Method"},
                0
        );
        reportTable = new JTable(tableModel);
        reportTable.getColumnModel().getColumn(0).setMinWidth(0); // Hide Appointment ID
        reportTable.getColumnModel().getColumn(0).setMaxWidth(0);

        JScrollPane scrollPane = new JScrollPane(reportTable);
        add(scrollPane, BorderLayout.CENTER);

        deleteButton = new JButton("Delete Selected Appointment");
        deleteButton.addActionListener(e -> deleteSelectedAppointment());
        add(deleteButton, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void generateReport() {
        String patientId = patientIdField.getText().trim();
        if (patientId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a valid Patient ID.");
            return;
        }

        String query = "SELECT a.appointment_id, pat.name AS patient_name, a.date AS appointment_date, a.time AS appointment_time, " +
                "d.name AS doctor_name, p.amount AS amount_paid, p.payment_date, p.method AS payment_method " +
                "FROM appointments a " +
                "JOIN doctors d ON a.doctor_id = d.doctor_id " +
                "JOIN patients pat ON a.patient_id = pat.patient_id " +
                "LEFT JOIN payments p ON a.patient_id = p.patient_id " +
                "WHERE a.patient_id = ?";

        try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/hospital_db", "root", "rootpassword");
             PreparedStatement stmt = connection.prepareStatement(query)) {

            stmt.setInt(1, Integer.parseInt(patientId));
            ResultSet resultSet = stmt.executeQuery();

            tableModel.setRowCount(0); // Clear previous data

            while (resultSet.next()) {
                Object[] row = new Object[8];
                row[0] = resultSet.getInt("appointment_id");  // hidden
                row[1] = resultSet.getString("patient_name");
                row[2] = resultSet.getDate("appointment_date");
                row[3] = resultSet.getTime("appointment_time");
                row[4] = resultSet.getString("doctor_name");
                row[5] = resultSet.getDouble("amount_paid");
                row[6] = resultSet.getDate("payment_date");
                row[7] = resultSet.getString("payment_method");

                tableModel.addRow(row);
            }

            if (tableModel.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this, "No data found for the given Patient ID.");
            }

        } catch (SQLException | NumberFormatException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error generating report.");
        }
    }

    private void deleteSelectedAppointment() {
        int selectedRow = reportTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select an appointment to delete.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete the selected appointment?", "Confirm Deletion", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) return;

        int appointmentId = (int) tableModel.getValueAt(selectedRow, 0); // First column is appointment_id

        String deleteQuery = "DELETE FROM appointments WHERE appointment_id = ?";
        try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/hospital_db", "root", "rootpassword");
             PreparedStatement stmt = conn.prepareStatement(deleteQuery)) {

            stmt.setInt(1, appointmentId);
            int rowsAffected = stmt.executeUpdate();

            if (rowsAffected > 0) {
                JOptionPane.showMessageDialog(this, "Appointment deleted successfully.");
                generateReport(); // Refresh table
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete appointment.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database error during deletion.");
        }
    }

    public static void main(String[] args) {
        new PatientReportForm();
    }
}
