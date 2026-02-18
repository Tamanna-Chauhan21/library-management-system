package ui;

import javax.swing.*;
import java.awt.*;

public class WelcomeFrame extends JFrame {

    public WelcomeFrame() {

        setTitle("Library Management System");
        setSize(450, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

        // ===== Heading =====
        JLabel welcomeLabel = new JLabel("Welcome to the Library Management System");
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 16));
        welcomeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        welcomeLabel.setBorder(BorderFactory.createEmptyBorder(40, 0, 30, 0));

        // ===== Buttons =====
        JButton userLoginBtn = new JButton("User Login");
        JButton adminLoginBtn = new JButton("Admin Login");

        userLoginBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        adminLoginBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        userLoginBtn.setMaximumSize(new Dimension(150, 30));
        adminLoginBtn.setMaximumSize(new Dimension(150, 30));

        // ===== Button Actions =====
        userLoginBtn.addActionListener(e -> {
            new UserLoginFrame().setVisible(true);
            dispose();
        });

        adminLoginBtn.addActionListener(e -> {
            new AdminLoginFrame().setVisible(true);
            dispose();
        });

        // Add components
        mainPanel.add(welcomeLabel);
        mainPanel.add(userLoginBtn);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        mainPanel.add(adminLoginBtn);

        add(mainPanel);
    }
}
