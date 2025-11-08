package view;

import db.DBConnection;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class EditProfileForm extends JFrame {
    private int userId;

    public EditProfileForm(int userId) {
        this.userId = userId;

        setTitle("Edit Doctor Profile");
        setSize(450, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        Font labelFont = new Font("Segoe UI", Font.BOLD, 14);
        Font fieldFont = new Font("Segoe UI", Font.PLAIN, 14);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Fields
        JTextField nameField = new JTextField();
        JTextField specializationField = new JTextField();
        JTextField contactField = new JTextField();

        nameField.setFont(fieldFont);
        specializationField.setFont(fieldFont);
        contactField.setFont(fieldFont);

        addField(panel, gbc, 0, "Name:", nameField, labelFont);
        addField(panel, gbc, 1, "Specialization:", specializationField, labelFont);
        addField(panel, gbc, 2, "Contact:", contactField, labelFont);

        // Buttons
        JButton saveButton = new JButton("Save Changes");
        JButton backButton = new JButton("Back");

        saveButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        saveButton.setBackground(new Color(0, 153, 76));
        saveButton.setForeground(Color.WHITE);

        backButton.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        gbc.gridx = 0;
        gbc.gridy = 3;
        panel.add(saveButton, gbc);
        gbc.gridx = 1;
        panel.add(backButton, gbc);

        saveButton.addActionListener(e -> {
            String name = nameField.getText();
            String specialization = specializationField.getText();
            String contact = contactField.getText();

            if (name.isEmpty() || specialization.isEmpty() || contact.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields.", "Validation Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (saveProfile(userId, name, specialization, contact)) {
                JOptionPane.showMessageDialog(this, "Profile updated successfully.");
                new ViewProfileForm(userId); // Refresh profile view
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to update profile.");
            }
        });

        backButton.addActionListener(e -> {
            new ViewProfileForm(userId);
            dispose();
        });

        add(panel);
        setVisible(true);
    }

    private void addField(JPanel panel, GridBagConstraints gbc, int row, String labelText, JTextField field, Font labelFont) {
        gbc.gridx = 0;
        gbc.gridy = row;
        JLabel label = new JLabel(labelText);
        label.setFont(labelFont);
        panel.add(label, gbc);

        gbc.gridx = 1;
        panel.add(field, gbc);
    }

    private boolean saveProfile(int userId, String name, String specialization, String contact) {
        String query = "UPDATE doctors SET name = ?, specialization = ?, contact = ? WHERE user_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement stmt = con.prepareStatement(query)) {
            stmt.setString(1, name);
            stmt.setString(2, specialization);
            stmt.setString(3, contact);
            stmt.setInt(4, userId);

            int updated = stmt.executeUpdate();
            return updated > 0;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    public static void main(String[] args) {
        new EditProfileForm(1); // Sample userId
    }
}
