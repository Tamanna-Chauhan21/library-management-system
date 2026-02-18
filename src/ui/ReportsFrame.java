package ui;

import javax.swing.*;
import java.awt.*;

public class ReportsFrame extends JFrame {

    public ReportsFrame() {

        setTitle("Reports - Library Management System");
        setSize(450, 380);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        // ===== HEADING =====
        JLabel heading = new JLabel("Available Reports");
        heading.setFont(new Font("Arial", Font.BOLD, 18));
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);
        heading.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0));

        // ===== REPORT BUTTONS =====
        JButton booksBtn = createReportButton("Master List of Books");
        JButton moviesBtn = createReportButton("Master List of Movies");
        JButton membershipsBtn = createReportButton("Master List of Memberships");
        JButton activeIssuesBtn = createReportButton("Active Issues");
        JButton overdueBtn = createReportButton("Overdue Returns");
        JButton pendingBtn = createReportButton("Pending Issue Requests");

        // ===== LOGOUT =====
        JPanel logoutPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton logoutBtn = new JButton("Log Out");
        logoutPanel.add(logoutBtn);

        logoutBtn.addActionListener(e -> {
            new WelcomeFrame().setVisible(true);
            dispose();
        });

        // ===== TEMP ACTIONS (PLACEHOLDERS) =====
        booksBtn.addActionListener(e -> {
    new MasterListBooksFrame().setVisible(true);
    dispose();
});

        moviesBtn.addActionListener(e -> {
    new MasterListMoviesFrame().setVisible(true);
    dispose();
});
    membershipsBtn.addActionListener(e -> {
    new MasterListMembershipFrame().setVisible(true);
    dispose();
});

        activeIssuesBtn.addActionListener(e ->
                JOptionPane.showMessageDialog(this, "Active Issues Report")
        );
        overdueBtn.addActionListener(e ->
                JOptionPane.showMessageDialog(this, "Overdue Returns Report")
        );
        pendingBtn.addActionListener(e ->
                JOptionPane.showMessageDialog(this, "Pending Issue Requests Report")
        );

        // ===== ADD COMPONENTS =====
        mainPanel.add(heading);
        mainPanel.add(booksBtn);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        mainPanel.add(moviesBtn);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        mainPanel.add(membershipsBtn);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        mainPanel.add(activeIssuesBtn);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        mainPanel.add(overdueBtn);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        mainPanel.add(pendingBtn);
        mainPanel.add(Box.createVerticalGlue());
        mainPanel.add(logoutPanel);

        add(mainPanel);
    }

    // ===== Helper Method =====
    private JButton createReportButton(String text) {
        JButton btn = new JButton(text);
        btn.setAlignmentX(Component.LEFT_ALIGNMENT);
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        return btn;
    }
}
