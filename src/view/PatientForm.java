package view;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.*;

public class PatientForm extends JFrame {

    private JTextField nameField, ageField, contactField;
    private JTextArea addressArea;
    private JComboBox<String> genderComboBox;
    private JButton submitButton;

    public PatientForm() {
        setTitle("Patient Registration Form");
        setSize(500, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        // Set font for labels and fields
        Font labelFont = new Font("Segoe UI", Font.BOLD, 14);
        Font fieldFont = new Font("Segoe UI", Font.PLAIN, 14);

        JLabel nameLabel = new JLabel("Name:");
        JLabel ageLabel = new JLabel("Age:");
        JLabel genderLabel = new JLabel("Gender:");
        JLabel contactLabel = new JLabel("Contact:");
        JLabel addressLabel = new JLabel("Address:");

        nameLabel.setFont(labelFont);
        ageLabel.setFont(labelFont);
        genderLabel.setFont(labelFont);
        contactLabel.setFont(labelFont);
        addressLabel.setFont(labelFont);

        nameField = new JTextField();
        ageField = new JTextField();
        contactField = new JTextField();

        nameField.setFont(fieldFont);
        ageField.setFont(fieldFont);
        contactField.setFont(fieldFont);

        addressArea = new JTextArea(4, 20);
        addressArea.setFont(fieldFont);
        addressArea.setLineWrap(true);
        addressArea.setWrapStyleWord(true);
        JScrollPane addressScrollPane = new JScrollPane(addressArea);

        String[] genders = {"Male", "Female", "Other"};
        genderComboBox = new JComboBox<>(genders);
        genderComboBox.setFont(fieldFont);

        submitButton = new JButton("Submit");
        submitButton.setFont(labelFont);
        submitButton.setBackground(new Color(0, 123, 255));
        submitButton.setForeground(Color.WHITE);

        JPanel formPanel = new JPanel();
        formPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(100, 149, 237), 2),
                "Enter Patient Details", TitledBorder.LEFT, TitledBorder.TOP, labelFont, Color.DARK_GRAY));

        GroupLayout layout = new GroupLayout(formPanel);
        formPanel.setLayout(layout);
        layout.setAutoCreateGaps(true);
        layout.setAutoCreateContainerGaps(true);

        layout.setHorizontalGroup(
            layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.TRAILING)
                    .addComponent(nameLabel)
                    .addComponent(ageLabel)
                    .addComponent(genderLabel)
                    .addComponent(contactLabel)
                    .addComponent(addressLabel))
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                    .addComponent(nameField)
                    .addComponent(ageField)
                    .addComponent(genderComboBox)
                    .addComponent(contactField)
                    .addComponent(addressScrollPane)
                    .addComponent(submitButton, GroupLayout.Alignment.TRAILING))
        );

        layout.setVerticalGroup(
            layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(nameLabel).addComponent(nameField))
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(ageLabel).addComponent(ageField))
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(genderLabel).addComponent(genderComboBox))
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(contactLabel).addComponent(contactField))
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                    .addComponent(addressLabel).addComponent(addressScrollPane))
                .addGap(20)
                .addComponent(submitButton)
        );

        add(formPanel);

        submitButton.addActionListener((ActionEvent e) -> {
            if (nameField.getText().isEmpty() || ageField.getText().isEmpty()
                || contactField.getText().isEmpty() || addressArea.getText().isEmpty()) {
                JOptionPane.showMessageDialog(PatientForm.this, "Please fill all fields.",
                        "Validation Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int age = -1;
            try {
                age = Integer.parseInt(ageField.getText());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(PatientForm.this, "Age must be a number.",
                        "Validation Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            insertPatientData(nameField.getText(), age, genderComboBox.getSelectedItem().toString(),
                    contactField.getText(), addressArea.getText());
        });

        setVisible(true);
    }

    private void insertPatientData(String name, int age, String gender, String contact, String address) {
        String url = "jdbc:mysql://localhost:3306/hospital_db";
        String user = "root";
        String password = "rootpassword";

        String query = "INSERT INTO patients (name, age, gender, contact, address) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, name);
            stmt.setInt(2, age);
            stmt.setString(3, gender);
            stmt.setString(4, contact);
            stmt.setString(5, address);

            int rowsInserted = stmt.executeUpdate();
            if (rowsInserted > 0) {
                JOptionPane.showMessageDialog(this, "Patient added successfully.");
                clearFields();
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error inserting data: " + e.getMessage(),
                    "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearFields() {
        nameField.setText("");
        ageField.setText("");
        contactField.setText("");
        addressArea.setText("");
        genderComboBox.setSelectedIndex(0);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(PatientForm::new);
    }
}
