package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class MasterListMembershipFrame extends JFrame {

    public MasterListMembershipFrame() {

        setTitle("List of Active Memberships");
        setSize(1200, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // ===== MAIN PANEL =====
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // ===== HEADING =====
        JLabel heading = new JLabel("List of Active Memberships", JLabel.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 18));
        mainPanel.add(heading, BorderLayout.NORTH);

        // ===== TABLE COLUMNS =====
        String[] columns = {
                "Membership Id",
                "Name of Member",
                "Contact Number",
                "Contact Address",
                "Aadhar Card No",
                "Start Date of Membership",
                "End Date of Membership",
                "Status (Active/Inactive)",
                "Amount Pending (Fine)"
        };

        // ===== TABLE MODEL =====
        DefaultTableModel model = new DefaultTableModel(columns, 5);
        JTable table = new JTable(model);
        table.setRowHeight(25);

        JScrollPane scrollPane = new JScrollPane(table);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // ===== BUTTONS =====
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 15));
        JButton backBtn = new JButton("Back");
        JButton confirmBtn = new JButton("Confirm");

        buttonPanel.add(backBtn);
        buttonPanel.add(confirmBtn);

        // ===== LOGOUT =====
        JPanel logoutPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton logoutBtn = new JButton("Log Out");
        logoutPanel.add(logoutBtn);

        JPanel southPanel = new JPanel(new BorderLayout());
        southPanel.add(buttonPanel, BorderLayout.CENTER);
        southPanel.add(logoutPanel, BorderLayout.SOUTH);

        mainPanel.add(southPanel, BorderLayout.SOUTH);

        // ===== ACTIONS =====
        confirmBtn.addActionListener(e -> {

            for (int row = 0; row < model.getRowCount(); row++) {
                for (int col = 0; col < model.getColumnCount(); col++) {

                    Object value = model.getValueAt(row, col);
                    if (value == null || value.toString().trim().isEmpty()) {
                        JOptionPane.showMessageDialog(
                                this,
                                "Please fill all details before confirming.",
                                "Validation Error",
                                JOptionPane.ERROR_MESSAGE
                        );
                        return;
                    }
                }
            }

            JOptionPane.showMessageDialog(
                    this,
                    "Membership details saved successfully.",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );
        });

        backBtn.addActionListener(e -> {
            new ReportsFrame().setVisible(true);
            dispose();
        });

        logoutBtn.addActionListener(e -> {
            new WelcomeFrame().setVisible(true);
            dispose();
        });

        add(mainPanel);
    }
}
