package view;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class PaymentForm extends JFrame {

    private PaymentRecordsForm paymentRecordsForm; // Reference to PaymentRecordsForm (optional)

    // No-arg constructor
    public PaymentForm() {
        this(null); // Call the parameterized constructor with null
    }

    // Constructor with PaymentRecordsForm
    public PaymentForm(PaymentRecordsForm paymentRecordsForm) {
        this.paymentRecordsForm = paymentRecordsForm;

        setTitle("Record Payment");
        setSize(500, 350); // Increased size for better layout
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        // Create font
        Font labelFont = new Font("Arial", Font.BOLD, 14);
        Font fieldFont = new Font("Arial", Font.PLAIN, 14);

        // Set up components
        JLabel patientIdLabel = new JLabel("Patient ID:");
        patientIdLabel.setFont(labelFont);
        JTextField patientIdField = new JTextField(20);
        patientIdField.setFont(fieldFont);

        JLabel amountLabel = new JLabel("Amount:");
        amountLabel.setFont(labelFont);
        JTextField amountField = new JTextField(20);
        amountField.setFont(fieldFont);

        JLabel paymentDateLabel = new JLabel("Payment Date (YYYY-MM-DD):");
        paymentDateLabel.setFont(labelFont);
        JTextField paymentDateField = new JTextField(20);
        paymentDateField.setFont(fieldFont);

        JLabel methodLabel = new JLabel("Payment Method:");
        methodLabel.setFont(labelFont);
        JTextField methodField = new JTextField(20);
        methodField.setFont(fieldFont);

        // Layout adjustments
        gbc.gridx = 0;
        gbc.gridy = 0;
        add(patientIdLabel, gbc);

        gbc.gridx = 1;
        add(patientIdField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        add(amountLabel, gbc);

        gbc.gridx = 1;
        add(amountField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        add(paymentDateLabel, gbc);

        gbc.gridx = 1;
        add(paymentDateField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        add(methodLabel, gbc);

        gbc.gridx = 1;
        add(methodField, gbc);

        // Save button
        JButton saveButton = new JButton("Save Payment");
        saveButton.setFont(fieldFont);
        saveButton.setBackground(new Color(50, 150, 255)); // Blue background
        saveButton.setForeground(Color.WHITE);
        saveButton.setFocusPainted(false);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        add(saveButton, gbc);

        // Action listener for saving payment data
        saveButton.addActionListener(e -> {
            String patientId = patientIdField.getText();
            String amount = amountField.getText();
            String paymentDate = paymentDateField.getText();
            String method = methodField.getText();

            if (savePayment(patientId, amount, paymentDate, method)) {
                JOptionPane.showMessageDialog(this, "Payment recorded successfully.");
                if (paymentRecordsForm != null) {
                    paymentRecordsForm.refreshPaymentRecords();
                }
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to record payment.");
            }
        });

        setVisible(true);
    }

    // Method to save payment data
    private boolean savePayment(String patientId, String amount, String paymentDate, String method) {
        String url = "jdbc:mysql://localhost:3306/hospital_db";
        String username = "root";
        String password = "rootpassword";

        try (Connection connection = DriverManager.getConnection(url, username, password)) {
            String query = "INSERT INTO payments (patient_id, amount, payment_date, method) VALUES (?, ?, ?, ?)";
            try (PreparedStatement stmt = connection.prepareStatement(query)) {
                stmt.setString(1, patientId);
                stmt.setString(2, amount);
                stmt.setString(3, paymentDate);
                stmt.setString(4, method);

                int rowsAffected = stmt.executeUpdate();
                return rowsAffected > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
