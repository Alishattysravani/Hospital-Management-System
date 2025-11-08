package view;

import controller.UserController;
import model.Doctor;

import javax.swing.*;
import java.awt.*;

public class ViewProfileForm extends JFrame {
    private JTextField usernameField, nameField, specializationField, contactField;

    public ViewProfileForm(int userId) {
        setTitle("Doctor Profile");
        setSize(450, 360);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        Doctor doctor = UserController.getDoctorProfile(userId);

        Font labelFont = new Font("Segoe UI", Font.BOLD, 14);
        Font fieldFont = new Font("Segoe UI", Font.PLAIN, 14);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        usernameField = new JTextField(doctor.getUsername());
        usernameField.setEditable(false);
        nameField = new JTextField(doctor.getName());
        nameField.setEditable(false);
        specializationField = new JTextField(doctor.getSpecialization());
        specializationField.setEditable(false);
        contactField = new JTextField(doctor.getContact());
        contactField.setEditable(false);

        usernameField.setFont(fieldFont);
        nameField.setFont(fieldFont);
        specializationField.setFont(fieldFont);
        contactField.setFont(fieldFont);

        addField(panel, gbc, 0, "Username:", usernameField, labelFont);
        addField(panel, gbc, 1, "Name:", nameField, labelFont);
        addField(panel, gbc, 2, "Specialization:", specializationField, labelFont);
        addField(panel, gbc, 3, "Contact:", contactField, labelFont);

        // Edit Button
        JButton editButton = new JButton("Edit Profile");
        styleButton(editButton, new Color(70, 130, 180));
        gbc.gridx = 1;
        gbc.gridy = 4;
        gbc.anchor = GridBagConstraints.EAST;
        panel.add(editButton, gbc);

        // Back to Dashboard Button
        JButton backButton = new JButton("Back to Dashboard");
        styleButton(backButton, new Color(100, 100, 100));
        gbc.gridy = 5;
        panel.add(backButton, gbc);

        editButton.addActionListener(e -> {
            new EditProfileForm(userId);
            dispose();
        });

        backButton.addActionListener(e -> {
            new DoctorDashboard(userId);
            dispose();
        });

        add(panel);
        setVisible(true);
    }

    private void addField(JPanel panel, GridBagConstraints gbc, int row, String labelText, JTextField textField, Font labelFont) {
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.anchor = GridBagConstraints.WEST;
        JLabel label = new JLabel(labelText);
        label.setFont(labelFont);
        panel.add(label, gbc);

        gbc.gridx = 1;
        panel.add(textField, gbc);
    }

    private void styleButton(JButton button, Color bgColor) {
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    public static void main(String[] args) {
        new ViewProfileForm(1); // Sample test userId
    }
}
