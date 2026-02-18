package ui;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class AdminLoginFrame extends JFrame {

    // Declare admins map at class level (clean structure)
    private Map<String, String> admins = new HashMap<>();

    public AdminLoginFrame() {

        // Add admin credentials
        admins.put("admin", "admin");
        admins.put("librarian", "lib123");

        setTitle("Admin Login");
        setSize(400, 250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        // ===== TITLE =====
        JLabel title = new JLabel("Library Management System");
        title.setFont(new Font("Arial", Font.BOLD, 14));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 15, 0));

        // ===== ADMIN ID =====
        JPanel userPanel = new JPanel(new FlowLayout());
        JLabel userLabel = new JLabel("Admin ID");
        JTextField userField = new JTextField(12);
        userPanel.add(userLabel);
        userPanel.add(userField);

        // ===== PASSWORD =====
        JPanel passPanel = new JPanel(new FlowLayout());
        JLabel passLabel = new JLabel("Password");
        JPasswordField passField = new JPasswordField(12);
        passPanel.add(passLabel);
        passPanel.add(passField);

        // ===== BUTTONS =====
        JPanel buttonPanel = new JPanel();
        JButton loginBtn = new JButton("Login");
        JButton backBtn = new JButton("Back");

        buttonPanel.add(backBtn);
        buttonPanel.add(loginBtn);

        // ===== BACK BUTTON =====
        backBtn.addActionListener(e -> {
            new WelcomeFrame().setVisible(true);
            dispose();
        });

        // ===== LOGIN BUTTON =====
        loginBtn.addActionListener(e -> {

            String adminId = userField.getText().trim();
            String password = new String(passField.getPassword()).trim();

            if (admins.containsKey(adminId) &&
                admins.get(adminId).equals(password)) {

                new AdminHomeFrame().setVisible(true);
                dispose();

            } else {
                JOptionPane.showMessageDialog(this, "Invalid Admin Credentials");
            }
        });

        // ===== ADD COMPONENTS =====
        panel.add(title);
        panel.add(userPanel);
        panel.add(passPanel);
        panel.add(buttonPanel);

        add(panel);
    }
}
