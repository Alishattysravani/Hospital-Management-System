package view;

import controller.UserController;
import model.Doctor;
import model.User;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class AddDoctorForm extends JFrame {

    private JTextField usernameField, passwordField, nameField, specializationField, contactField;

    public AddDoctorForm() {
        setTitle("Add Doctor");
        setSize(400, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(8, 2, 10, 10)); // Increased rows for the button spacing

        // Set background color for the form
        getContentPane().setBackground(new Color(240, 240, 240)); // Light gray background

        // Input fields
        usernameField = new JTextField();
        passwordField = new JTextField();
        nameField = new JTextField();
        specializationField = new JTextField();
        contactField = new JTextField();

        // Styling Labels
        Font labelFont = new Font("Arial", Font.PLAIN, 14);
        Color labelColor = new Color(0, 102, 204); // Blue color for labels

        // Labels and fields with background color
        add(createStyledLabel("Username:"));
        usernameField.setBackground(new Color(255, 255, 255)); // White background for input
        usernameField.setFont(new Font("Arial", Font.PLAIN, 14)); // Set the font
        add(usernameField);

        add(createStyledLabel("Password:"));
        passwordField.setBackground(new Color(255, 255, 255)); // White background for input
        passwordField.setFont(new Font("Arial", Font.PLAIN, 14)); // Set the font
        add(passwordField);

        add(createStyledLabel("Name:"));
        nameField.setBackground(new Color(255, 255, 255)); // White background for input
        nameField.setFont(new Font("Arial", Font.PLAIN, 14)); // Set the font
        add(nameField);

        add(createStyledLabel("Specialization:"));
        specializationField.setBackground(new Color(255, 255, 255)); // White background for input
        specializationField.setFont(new Font("Arial", Font.PLAIN, 14)); // Set the font
        add(specializationField);

        add(createStyledLabel("Contact:"));
        contactField.setBackground(new Color(255, 255, 255)); // White background for input
        contactField.setFont(new Font("Arial", Font.PLAIN, 14)); // Set the font
        add(contactField);

        // Add Button
        JButton addButton = createStyledButton("Add Doctor");
        add(new JLabel()); // empty label for spacing
        add(addButton);

        addButton.addActionListener(e -> {
            String username = usernameField.getText();
            String password = passwordField.getText();
            String name = nameField.getText();
            String specialization = specializationField.getText();
            String contact = contactField.getText();

            // Step 1: Create User object and insert into users table
            User user = new User(username, password, "doctor");
            int generatedUserId = UserController.addUser(user);

            if (generatedUserId > 0) {
                // Step 2: Create Doctor object and insert into doctors table
                Doctor doctor = new Doctor(generatedUserId, name, specialization, contact);
                boolean success = UserController.addDoctorDetails(doctor);

                if (success) {
                    JOptionPane.showMessageDialog(this, "Doctor added successfully!");
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to add doctor details.");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Failed to create user.");
            }
        });

        setVisible(true);
    }

    // Method for creating styled labels
    private JLabel createStyledLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.PLAIN, 14));
        label.setForeground(new Color(0, 102, 204)); // Blue color for labels
        return label;
    }

    // Method for creating styled buttons
    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.PLAIN, 16));
        button.setBackground(new Color(66, 133, 244));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(300, 40));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        // Hover effect for button
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                button.setBackground(new Color(33, 113, 194));
            }

            public void mouseExited(MouseEvent evt) {
                button.setBackground(new Color(66, 133, 244));
            }
        });

        return button;
    }

    public static void main(String[] args) {
        new AddDoctorForm();
    }
}
