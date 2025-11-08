package view;

import controller.UserController;
import model.User;
import model.Receptionist;

import javax.swing.*;
import java.awt.*;

public class AddReceptionistForm extends JFrame {

    public AddReceptionistForm() {
        setTitle("Add Receptionist");
        setSize(450, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);

        // Use GridBagLayout for flexible styling
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        Font labelFont = new Font("Arial", Font.PLAIN, 14);
        Font fieldFont = new Font("Arial", Font.PLAIN, 14);

        JLabel usernameLabel = new JLabel("Username:");
        JTextField usernameField = new JTextField();
        usernameLabel.setFont(labelFont);
        usernameField.setFont(fieldFont);

        JLabel passwordLabel = new JLabel("Password:");
        JPasswordField passwordField = new JPasswordField();
        passwordLabel.setFont(labelFont);
        passwordField.setFont(fieldFont);

        JLabel nameLabel = new JLabel("Name:");
        JTextField nameField = new JTextField();
        nameLabel.setFont(labelFont);
        nameField.setFont(fieldFont);

        JLabel contactLabel = new JLabel("Contact:");
        JTextField contactField = new JTextField();
        contactLabel.setFont(labelFont);
        contactField.setFont(fieldFont);

        JButton addBtn = new JButton("Add Receptionist");
        addBtn.setFont(new Font("Arial", Font.BOLD, 14));
        addBtn.setBackground(new Color(66, 133, 244));
        addBtn.setForeground(Color.WHITE);

        // Add components to layout
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(usernameLabel, gbc);
        gbc.gridx = 1;
        panel.add(usernameField, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(passwordLabel, gbc);
        gbc.gridx = 1;
        panel.add(passwordField, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(nameLabel, gbc);
        gbc.gridx = 1;
        panel.add(nameField, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(contactLabel, gbc);
        gbc.gridx = 1;
        panel.add(contactField, gbc);

        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(addBtn, gbc);

        add(panel);

        // Button action
        addBtn.addActionListener(e -> {
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword()).trim();
            String name = nameField.getText().trim();
            String contact = contactField.getText().trim();

            if (username.isEmpty() || password.isEmpty() || name.isEmpty() || contact.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields.");
                return;
            }

            User user = new User(username, password, "Receptionist");
            int userId = UserController.addUser(user);
            if (userId > 0) {
                Receptionist rec = new Receptionist(userId, name, contact);
                if (UserController.addReceptionistDetails(rec)) {
                    JOptionPane.showMessageDialog(this, "Receptionist added successfully.");
                    // Clear fields
                    usernameField.setText("");
                    passwordField.setText("");
                    nameField.setText("");
                    contactField.setText("");
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to add receptionist details.");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Failed to create receptionist user.");
            }
        });

        setVisible(true);
    }
}
