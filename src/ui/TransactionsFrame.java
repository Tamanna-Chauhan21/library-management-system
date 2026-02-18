package ui;

import javax.swing.*;
import java.awt.*;

public class TransactionsFrame extends JFrame {

    public TransactionsFrame() {

        setTitle("Transactions - Library Management System");
        setSize(500, 350);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // ===== HEADING =====
        JLabel heading = new JLabel("Transactions");
        heading.setFont(new Font("Arial", Font.BOLD, 18));
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);
        heading.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0));

        // ===== BUTTONS =====
        JButton checkBtn = new JButton("Is Book Available?");
        JButton issueBtn = new JButton("Issue Book");
        JButton returnBtn = new JButton("Return Book");
        JButton fineBtn = new JButton("Pay Fine");

        checkBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        issueBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        returnBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        fineBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        checkBtn.setMaximumSize(new Dimension(200, 35));
        issueBtn.setMaximumSize(new Dimension(200, 35));
        returnBtn.setMaximumSize(new Dimension(200, 35));
        fineBtn.setMaximumSize(new Dimension(200, 35));

        // ===== LOGOUT =====
        JPanel logoutPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton logoutBtn = new JButton("Log Out");
        logoutPanel.add(logoutBtn);

        logoutBtn.addActionListener(e -> {
            new WelcomeFrame().setVisible(true);
            dispose();
        });

        // ===== TEMP ACTIONS =====
        checkBtn.addActionListener(e -> {
    new CheckAvailabilityFrame().setVisible(true);
    dispose();
});


     issueBtn.addActionListener(e -> {
    new IssueBookFrame().setVisible(true);
    dispose();
});


    returnBtn.addActionListener(e -> {
    new ReturnBookFrame().setVisible(true);
    dispose();
});

    fineBtn.addActionListener(e -> {
    new PayFineFrame().setVisible(true);
    dispose();
});


        // ===== ADD COMPONENTS =====
        mainPanel.add(heading);
        mainPanel.add(checkBtn);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        mainPanel.add(issueBtn);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        mainPanel.add(returnBtn);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        mainPanel.add(fineBtn);
        mainPanel.add(Box.createVerticalGlue());
        mainPanel.add(logoutPanel);

        add(mainPanel);
    }
}
