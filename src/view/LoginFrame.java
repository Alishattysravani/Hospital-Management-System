package view;

import controller.UserController;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class LoginFrame extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JComboBox<String> roleCombo;

    public LoginFrame() {
        setTitle("Hospital Management System - Login");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(5, 2, 10, 10));

        // Set frame background
        getContentPane().setBackground(new Color(250, 250, 250));

        // Username Field
        add(new JLabel("Username:"));
        usernameField = new JTextField();
        usernameField.setFont(new Font("Arial", Font.PLAIN, 14));
        add(usernameField);

        // Password Field
        add(new JLabel("Password:"));
        passwordField = new JPasswordField();
        passwordField.setFont(new Font("Arial", Font.PLAIN, 14));
        add(passwordField);

        // Role Selection ComboBox
        add(new JLabel("Select Role:"));
        roleCombo = new JComboBox<>(new String[]{"Admin", "Doctor", "Receptionist"});
        roleCombo.setFont(new Font("Arial", Font.PLAIN, 14));
        add(roleCombo);

        // Login Button
        JButton loginButton = createStyledButton("Login");
        add(loginButton);

        // Exit Button
        JButton exitButton = createStyledButton("Exit");
        add(exitButton);

        // Login Button Action
        loginButton.addActionListener(e -> {
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword()).trim();
            String selectedRole = (String) roleCombo.getSelectedItem();

            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter username and password", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int userId = UserController.authenticateUser(username, password);
            String dbRole = UserController.getUserRole(userId);

            if (userId != -1 && dbRole != null) {
                if (!dbRole.equals(selectedRole)) {
                    JOptionPane.showMessageDialog(this, "Incorrect role selected for this user!", "Login Failed", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                JOptionPane.showMessageDialog(this, "Login successful! Role: " + dbRole);

                // Open respective dashboard
                switch (dbRole) {
                    case "Admin":
                        new AdminDashboard(); break;
                    case "Doctor":
                        new DoctorDashboard(userId); break;
                    case "Receptionist":
                        new ReceptionistDashboard(); break;
                }

                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid username or password", "Login Failed", JOptionPane.ERROR_MESSAGE);
            }
        });

        // Exit Button Action
        exitButton.addActionListener(e -> System.exit(0));

        setVisible(true);
    }

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.PLAIN, 16));
        button.setBackground(new Color(66, 133, 244));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(300, 40));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        // Hover effect for buttons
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
        new LoginFrame();
    }
}
