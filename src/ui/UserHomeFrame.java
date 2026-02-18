package ui;

import javax.swing.*;
import java.awt.*;

public class UserHomeFrame extends JFrame {

    public UserHomeFrame() {

        setTitle("User Home - Library Management System");
        setSize(700, 420);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        // ===== HOME PAGE HEADING =====
        JLabel homeHeading = new JLabel("Home Page");
        homeHeading.setFont(new Font("Arial", Font.BOLD, 18));
        homeHeading.setAlignmentX(Component.CENTER_ALIGNMENT);
        homeHeading.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0));

        // ===== BUTTONS =====
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 5));
        JButton reportsBtn = new JButton("Reports");
        JButton transactionsBtn = new JButton("Transactions");

        buttonPanel.add(reportsBtn);
        buttonPanel.add(transactionsBtn);

        // ===== PRODUCT DETAILS =====
        JLabel productTitle = new JLabel("Product Details");
        productTitle.setFont(new Font("Arial", Font.BOLD, 14));
        productTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        productTitle.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));

        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT, 90, 5));
        header.add(new JLabel("Code No From"));
        header.add(new JLabel("Code No To"));
        header.add(new JLabel("Category"));

        JPanel row1 = createRow("SC(B/M)000001", "SC(B/M)000004", "Science");
        JPanel row2 = createRow("EC(B/M)000001", "EC(B/M)000004", "Economics");
        JPanel row3 = createRow("FC(B/M)000001", "FC(B/M)000004", "Fiction");
        JPanel row4 = createRow("CH(B/M)000001", "CH(B/M)000004", "Children");
        JPanel row5 = createRow("PD(B/M)000001", "PD(B/M)000004", "Personal Development");

        // ===== LOGOUT =====
        JPanel logoutPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton logoutBtn = new JButton("Log Out");
        logoutPanel.add(logoutBtn);

        logoutBtn.addActionListener(e -> {
            new WelcomeFrame().setVisible(true);
            dispose();
        });

        reportsBtn.addActionListener(e -> {
    new ReportsFrame().setVisible(true);
    dispose();
});

        transactionsBtn.addActionListener(e -> {
    new TransactionsFrame().setVisible(true);
    dispose();
});


        // ===== ADD ALL =====
        mainPanel.add(homeHeading);
        mainPanel.add(buttonPanel);
        mainPanel.add(productTitle);
        mainPanel.add(header);
        mainPanel.add(row1);
        mainPanel.add(row2);
        mainPanel.add(row3);
        mainPanel.add(row4);
        mainPanel.add(row5);
        mainPanel.add(Box.createVerticalGlue());
        mainPanel.add(logoutPanel);

        add(mainPanel);
    }

    // ===== Helper Method =====
    private JPanel createRow(String from, String to, String category) {
        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 90, 5));
        row.add(new JLabel(from));
        row.add(new JLabel(to));
        row.add(new JLabel(category));
        return row;
    }
}
