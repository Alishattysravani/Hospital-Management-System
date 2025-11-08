package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.sql.*;

public class PaymentRecordsForm extends JFrame {

    private JTable paymentTable;
    private JScrollPane scrollPane;
    private DefaultTableModel model;
    private JButton deleteButton; // Delete button

    public PaymentRecordsForm() {
        setTitle("View Payment Records");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        // Main panel with padding and background
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        mainPanel.setBackground(Color.WHITE);

        JLabel titleLabel = new JLabel("Payment Records", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titleLabel.setForeground(new Color(0, 102, 153));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0));

        // Create table and model
        String[] columnNames = {"Patient ID", "Patient Name", "Amount", "Payment Date", "Payment Method"};
        model = new DefaultTableModel(columnNames, 0);
        paymentTable = new JTable(model);

        // Table styling
        paymentTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        paymentTable.setRowHeight(28);
        paymentTable.setGridColor(new Color(220, 220, 220));
        paymentTable.setSelectionBackground(new Color(204, 229, 255));
        paymentTable.setSelectionForeground(Color.BLACK);

        JTableHeader header = paymentTable.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 15));
        header.setBackground(new Color(0, 102, 153));
        header.setForeground(Color.WHITE);
        header.setReorderingAllowed(false);

        scrollPane = new JScrollPane(paymentTable);
        scrollPane.setBorder(BorderFactory.createLineBorder(Color.GRAY));

        // Create Delete button
        deleteButton = new JButton("Delete Payment");
        deleteButton.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        deleteButton.setBackground(new Color(255, 99, 71)); // Tomato red
        deleteButton.setForeground(Color.WHITE);
        deleteButton.setFocusPainted(false);

        // Action listener for Delete button
        deleteButton.addActionListener(e -> deleteSelectedPayment());

        // Create a panel for buttons and add delete button
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.add(deleteButton);

        // Add components to panel
        mainPanel.add(titleLabel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // Load data
        fetchPaymentRecords();

        setVisible(true);
    }

    private void fetchPaymentRecords() {
        String url = "jdbc:mysql://localhost:3306/hospital_db";
        String username = "root";
        String password = "rootpassword";

        try (Connection connection = DriverManager.getConnection(url, username, password);
             Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT p.patient_id, p.name, pay.amount, pay.payment_date, pay.method " +
                                              "FROM payments pay " +
                                              "JOIN patients p ON pay.patient_id = p.patient_id")) {

            model.setRowCount(0);

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getString("patient_id"),
                        rs.getString("name"),
                        rs.getString("amount"),
                        rs.getString("payment_date"),
                        rs.getString("method")
                });
            }

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error fetching payment records.", "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteSelectedPayment() {
        int selectedRow = paymentTable.getSelectedRow();
        if (selectedRow >= 0) {
            String patientId = (String) model.getValueAt(selectedRow, 0); // Get patient ID from selected row

            // Confirm deletion
            int confirmation = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this payment record?", "Delete Payment", JOptionPane.YES_NO_OPTION);

            if (confirmation == JOptionPane.YES_OPTION) {
                if (deletePayment(patientId)) {
                    model.removeRow(selectedRow); // Remove the row from the table
                    JOptionPane.showMessageDialog(this, "Payment record deleted successfully.");
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to delete payment record.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "Please select a payment record to delete.", "No Selection", JOptionPane.WARNING_MESSAGE);
        }
    }

    private boolean deletePayment(String patientId) {
        String url = "jdbc:mysql://localhost:3306/hospital_db";
        String username = "root";
        String password = "rootpassword";

        try (Connection connection = DriverManager.getConnection(url, username, password)) {
            String query = "DELETE FROM payments WHERE patient_id = ?";
            try (PreparedStatement stmt = connection.prepareStatement(query)) {
                stmt.setString(1, patientId);
                int rowsAffected = stmt.executeUpdate();
                return rowsAffected > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public void refreshPaymentRecords() {
        fetchPaymentRecords();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(PaymentRecordsForm::new);
    }
}
