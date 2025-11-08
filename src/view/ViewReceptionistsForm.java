package view;

import db.DBConnection;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.*;

public class ViewReceptionistsForm extends JFrame {

    private JTable table;
    private DefaultTableModel model;

    public ViewReceptionistsForm() {
        setTitle("View Receptionists");
        setSize(700, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        // Table model and JTable
        model = new DefaultTableModel(new String[]{"Receptionist ID", "Name", "Contact"}, 0) {
            public boolean isCellEditable(int row, int column) {
                return false; // Make table read-only
            }
        };

        table = new JTable(model);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setRowHeight(25);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 15));
        header.setBackground(new Color(70, 130, 180));
        header.setForeground(Color.WHITE);

        loadReceptionists();

        JScrollPane scrollPane = new JScrollPane(table);

        // Delete button
        JButton deleteButton = new JButton("Delete Selected");
        deleteButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        deleteButton.setBackground(new Color(220, 53, 69));
        deleteButton.setForeground(Color.WHITE);
        deleteButton.setFocusPainted(false);

        deleteButton.addActionListener((ActionEvent e) -> deleteSelectedReceptionist());

        // Layout
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(deleteButton, BorderLayout.SOUTH);

        add(panel);
        setVisible(true);
    }

    private void loadReceptionists() {
        model.setRowCount(0); // Clear existing rows
        try (Connection con = DBConnection.getConnection()) {
            String query = "SELECT receptionist_id, name, contact FROM receptionists";
            ResultSet rs = con.prepareStatement(query).executeQuery();
            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("receptionist_id"),
                        rs.getString("name"),
                        rs.getString("contact")
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading receptionists: " + e.getMessage(),
                    "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteSelectedReceptionist() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a receptionist to delete.",
                    "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int receptionistId = (int) model.getValueAt(selectedRow, 0);
        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete this receptionist?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            try (Connection con = DBConnection.getConnection()) {
                String query = "DELETE FROM receptionists WHERE receptionist_id = ?";
                PreparedStatement stmt = con.prepareStatement(query);
                stmt.setInt(1, receptionistId);
                int rowsDeleted = stmt.executeUpdate();

                if (rowsDeleted > 0) {
                    model.removeRow(selectedRow);
                    JOptionPane.showMessageDialog(this, "Receptionist deleted successfully.",
                            "Success", JOptionPane.INFORMATION_MESSAGE);
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error deleting receptionist: " + e.getMessage(),
                        "Database Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ViewReceptionistsForm::new);
    }
}
