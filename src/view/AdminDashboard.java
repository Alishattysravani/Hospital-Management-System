package view;

import javax.swing.*;
import java.awt.*;

public class AdminDashboard extends JFrame {

    public AdminDashboard() {
        setTitle("Admin Dashboard");
        setSize(600, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        // Set layout manager
        setLayout(new BorderLayout());

        // Welcome label
        JLabel titleLabel = new JLabel("Welcome to the Admin Dashboard!", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        add(titleLabel, BorderLayout.NORTH);

        // Button panel with GridBagLayout
        JPanel buttonPanel = new JPanel(new GridBagLayout());
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        Font buttonFont = new Font("Segoe UI", Font.PLAIN, 16);

        // Create and style buttons
        JButton addDoctorButton = createStyledButton("Add Doctor", buttonFont);
        JButton addReceptionistButton = createStyledButton("Add Receptionist", buttonFont);
        JButton viewPaymentsButton = createStyledButton("View Payment Records", buttonFont);
        JButton managePatientsButton = createStyledButton("Manage Patients", buttonFont);
        JButton viewDoctorsButton = createStyledButton("View Doctors", buttonFont);
        JButton viewReceptionistsButton = createStyledButton("View Receptionists", buttonFont);
        JButton viewPatientsButton = createStyledButton("View Patients", buttonFont);
        JButton logoutButton = createStyledButton("Logout", buttonFont);
        logoutButton.setBackground(new Color(220, 53, 69)); // Red logout button

        // Action Listeners (link to respective forms)
        addDoctorButton.addActionListener(e -> new AddDoctorForm());
        addReceptionistButton.addActionListener(e -> new AddReceptionistForm());
        viewPaymentsButton.addActionListener(e -> new PaymentRecordsForm());
        managePatientsButton.addActionListener(e -> new PatientForm());
        viewDoctorsButton.addActionListener(e -> new ViewDoctorsForm());
        viewReceptionistsButton.addActionListener(e -> new ViewReceptionistsForm());
        viewPatientsButton.addActionListener(e -> new ViewPatientsForm());

        logoutButton.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to log out?", "Logout", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                dispose(); // Close dashboard
                // Optionally open login screen
            }
        });

        // Add buttons to panel
        buttonPanel.add(addDoctorButton, gbc); gbc.gridy = 1;
        buttonPanel.add(addReceptionistButton, gbc); gbc.gridy = 2;
        buttonPanel.add(viewPaymentsButton, gbc); gbc.gridy = 3;
        buttonPanel.add(managePatientsButton, gbc); gbc.gridy = 4;
        buttonPanel.add(viewDoctorsButton, gbc); gbc.gridy = 5;
        buttonPanel.add(viewReceptionistsButton, gbc); gbc.gridy = 6;
        buttonPanel.add(viewPatientsButton, gbc); gbc.gridy = 7;
        buttonPanel.add(logoutButton, gbc);

        // Add button panel to center
        add(buttonPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    private JButton createStyledButton(String text, Font font) {
        JButton button = new JButton(text);
        button.setFont(font);
        button.setBackground(new Color(66, 133, 244));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
        button.setPreferredSize(new Dimension(300, 40));
        return button;
    }

    public static void main(String[] args) {
        new AdminDashboard();
    }
}
