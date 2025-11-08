package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.sql.*;

public class ViewAppointmentsForm extends JFrame {
private JTable appointmentsTable;
private DefaultTableModel tableModel;


public ViewAppointmentsForm() {
    setTitle("All Appointments");
    setSize(800, 500);
    setLocationRelativeTo(null);
    setDefaultCloseOperation(DISPOSE_ON_CLOSE);

    JPanel mainPanel = new JPanel(new BorderLayout());
    mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
    mainPanel.setBackground(Color.WHITE);

    JLabel titleLabel = new JLabel("Appointments List", SwingConstants.CENTER);
    titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
    titleLabel.setForeground(new Color(0, 102, 153));
    titleLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0));

    // Setup table and model
    tableModel = new DefaultTableModel(new Object[]{
            "Appointment ID", "Patient ID", "Doctor ID", "Date", "Time", "Notes"
    }, 0);

    appointmentsTable = new JTable(tableModel);
    appointmentsTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    appointmentsTable.setRowHeight(28);
    appointmentsTable.setGridColor(new Color(220, 220, 220));
    appointmentsTable.setSelectionBackground(new Color(204, 229, 255));
    appointmentsTable.setSelectionForeground(Color.BLACK);

    JTableHeader header = appointmentsTable.getTableHeader();
    header.setFont(new Font("Segoe UI", Font.BOLD, 15));
    header.setBackground(new Color(0, 102, 153));
    header.setForeground(Color.WHITE);
    header.setReorderingAllowed(false);

    JScrollPane scrollPane = new JScrollPane(appointmentsTable);
    scrollPane.setBorder(BorderFactory.createLineBorder(Color.GRAY));

    mainPanel.add(titleLabel, BorderLayout.NORTH);
    mainPanel.add(scrollPane, BorderLayout.CENTER);

    add(mainPanel);
    loadAppointments();

    setVisible(true);
}

private void loadAppointments() {
    tableModel.setRowCount(0);

    String query = "SELECT * FROM appointments";
    String url = "jdbc:mysql://localhost:3306/hospital_db";
    String username = "root";
    String password = "rootpassword";

    try (Connection connection = DriverManager.getConnection(url, username, password);
         Statement stmt = connection.createStatement();
         ResultSet rs = stmt.executeQuery(query)) {

        while (rs.next()) {
            Object[] row = {
                    rs.getInt("appointment_id"),
                    rs.getInt("patient_id"),
                    rs.getInt("doctor_id"),
                    rs.getDate("date"),
                    rs.getTime("time"),
                    rs.getString("notes")
            };
            tableModel.addRow(row);
        }

    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error loading appointments.", "Database Error", JOptionPane.ERROR_MESSAGE);
    }
}

public static void main(String[] args) {
    SwingUtilities.invokeLater(ViewAppointmentsForm::new);
}


} 
