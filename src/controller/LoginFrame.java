package controller;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import view.DoctorDashboard; // Ensure this is the correct package for DoctorDashboard

public class LoginFrame extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;

    public LoginFrame() {
        setTitle("Login");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(3, 2, 10, 10));

        // Username and password input fields
        add(new JLabel("Username:"));
        usernameField = new JTextField();
        add(usernameField);

        add(new JLabel("Password:"));
        passwordField = new JPasswordField();
        add(passwordField);

        // Login button
        loginButton = new JButton("Login");
        add(loginButton);

        // Handle login button click
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Get input values
                String username = usernameField.getText();
                String password = new String(passwordField.getPassword());

                // Authenticate user (this should return a valid doctorId if successful)
                int doctorId = UserController.authenticateUser(username, password);

                // If authentication is successful, open the Doctor Dashboard and pass the doctorId
                if (doctorId != -1) {
                    // Pass the doctorId to DoctorDashboard constructor
                    DoctorDashboard dashboard = new DoctorDashboard(doctorId);
                    dashboard.setVisible(true);
                    dispose(); // Close the LoginForm
                } else {
                    // Show error message if login failed
                    JOptionPane.showMessageDialog(LoginFrame.this, "Invalid credentials");
                }
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new LoginFrame(); // Create and display the login frame
    }
}

