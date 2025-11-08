package view;

import javax.swing.*;
import java.awt.*;

public class DoctorDashboard extends JFrame {
    private JButton viewProfileBtn;
    private JButton editProfileBtn;
    private JButton viewAppointmentsBtn;

    // Assuming the userId is passed or available (You can fetch it based on the logged-in user)
    private int userId;

    public DoctorDashboard(int userId) {
        this.userId = userId; // Store the userId

        setTitle("Doctor Dashboard");
        setSize(400, 350);  // Adjusted size to accommodate new button
        setLocationRelativeTo(null);
        setLayout(new GridLayout(4, 1, 10, 10)); // Adjusted to 4 rows for the new button

        // Set the frame's background color
        getContentPane().setBackground(new Color(245, 245, 245));

        // View Profile Button
        viewProfileBtn = createStyledButton("View Profile");
        viewProfileBtn.addActionListener(e -> {
            // Open the ViewProfileForm with the current userId
            new ViewProfileForm(userId); 
            dispose(); // Close the current dashboard
        });

        // Edit Profile Button
        editProfileBtn = createStyledButton("Edit Profile");
        editProfileBtn.addActionListener(e -> {
            // Open the EditProfileForm with the current userId
            new EditProfileForm(userId);
            dispose(); // Close the current dashboard
        });

        // View Appointments Button
        viewAppointmentsBtn = createStyledButton("View Appointments");
        viewAppointmentsBtn.addActionListener(e -> {
            // Open the ViewAppointmentsForm with the current userId
            new ViewAppointmentsForm();
            dispose(); // Close the current dashboard
        });

        // Add buttons to the dashboard layout
        add(viewProfileBtn);
        add(editProfileBtn);
        add(viewAppointmentsBtn);

        setVisible(true);
    }

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        button.setBackground(new Color(66, 133, 244));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
        button.setPreferredSize(new Dimension(300, 50));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        
        // Hover effect for buttons
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(33, 113, 194));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(66, 133, 244));
            }
        });

        return button;
    }

    public static void main(String[] args) {
        // Assuming userId is available (use actual userId in practice)
        int loggedInUserId = 1; // For testing purposes, you can use an actual logged-in user ID
        new DoctorDashboard(loggedInUserId);
    }
}
