package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class ReceptionistDashboard extends JFrame {

    public ReceptionistDashboard() {
        setTitle("Receptionist Dashboard");
        setSize(500, 600); // Increased size for the new button
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(9, 1, 10, 10)); // Adjusted to 9 rows for new buttons

        // Set background color for the frame
        getContentPane().setBackground(new Color(240, 240, 240));

        // Welcome Label
        JLabel label = new JLabel("Welcome to the Receptionist Dashboard!", SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 16));
        label.setForeground(new Color(0, 102, 204)); // Blue color for the label
        add(label);

        // Buttons
        JButton addPatientButton = createStyledButton("Add Patient");
        JButton manageAppointmentsButton = createStyledButton("Manage Appointments");
        JButton viewAppointmentsButton = createStyledButton("View Appointments");
        JButton managePaymentsButton = createStyledButton("Manage Payments");
        JButton viewDoctorsButton = createStyledButton("View Doctors");
        JButton generateReportButton = createStyledButton("Generate Report (Based on Patient)");
        JButton logoutButton = createStyledButton("Logout");

        // Adding buttons to the frame
        add(addPatientButton);
        add(manageAppointmentsButton);
        add(viewAppointmentsButton);
        add(managePaymentsButton);
        add(viewDoctorsButton);
        add(generateReportButton);
        add(logoutButton);

        // Event Listeners
        addPatientButton.addActionListener(e -> new PatientForm());
        manageAppointmentsButton.addActionListener(e -> new AppointmentForm());
        viewAppointmentsButton.addActionListener(e -> new ViewAppointmentsForm());
        managePaymentsButton.addActionListener(e -> new PaymentForm());
        viewDoctorsButton.addActionListener(e -> new ViewDoctorsForm());

        generateReportButton.addActionListener(e -> new PatientReportForm());
        
        logoutButton.addActionListener(e -> {
            dispose();
            new LoginFrame();
        });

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
        new ReceptionistDashboard();
    }
}
