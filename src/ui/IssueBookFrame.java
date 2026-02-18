package ui;

import javax.swing.*;
import java.awt.*;
import java.util.Date;

public class IssueBookFrame extends JFrame {

    public IssueBookFrame() {

        setTitle("Issue Book - Library Management System");
        setSize(600, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        // ===== HEADING =====
        JLabel heading = new JLabel("Issue Book");
        heading.setFont(new Font("Arial", Font.BOLD, 18));
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);
        heading.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0));

        // ===== BOOK NAME =====
        JPanel bookPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 5));
        JLabel bookLabel = new JLabel("Book Name");

        String[] books = {
                "-- Select Book --",
                "Theory of Relativity",
                "Physical Chem",
                "Nature of Nature",
                "Principles of Economics",
                "Magical Stories",
                "The Little Prince",
                "Verity",
                "The Alchemist",
                "Atomic Habits",
                "The Art of Being Alone"
        };

        JComboBox<String> bookCombo = new JComboBox<>(books);
        bookCombo.setPreferredSize(new Dimension(220, 25));

        bookPanel.add(bookLabel);
        bookPanel.add(bookCombo);

        // ===== AUTHOR =====
        JPanel authorPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 42, 5));
        JLabel authorLabel = new JLabel("Author");

        String[] authors = {
                "-- Select Author --",
                "Albert Einstein",
                "David W. Ball",
                "Enric Sala",
                "Alfred Marshall",
                "Ruskin Bond",
                "Antoine de Saint",
                "Colleen Hoover",
                "Paulo Coelho",
                "James Clear",
                "Renuka Gavrani"
        };

        JComboBox<String> authorCombo = new JComboBox<>(authors);
        authorCombo.setPreferredSize(new Dimension(220, 25));

        authorPanel.add(authorLabel);
        authorPanel.add(authorCombo);

        // ===== SERIAL NO (DROPDOWN) =====
        JPanel serialPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 33, 5));
        JLabel serialLabel = new JLabel("Serial No");

        String[] serials = {
                "-- Select Serial --",
                "100A","100B","100C","100D","100E",
                "100F","100G","100H","100I","100J"
        };

        JComboBox<String> serialCombo = new JComboBox<>(serials);
        serialCombo.setPreferredSize(new Dimension(150, 25));

        serialPanel.add(serialLabel);
        serialPanel.add(serialCombo);
        serialPanel.add(new JLabel("(Mandatory)"));

        // ===== ISSUE DATE (CALENDAR) =====
        JPanel issuePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 30, 5));
        JLabel issueLabel = new JLabel("Issue Date");

        SpinnerDateModel issueDateModel = new SpinnerDateModel(
                new Date(), null, null, java.util.Calendar.DAY_OF_MONTH
        );
        JSpinner issueDateSpinner = new JSpinner(issueDateModel);
        JSpinner.DateEditor issueEditor =
                new JSpinner.DateEditor(issueDateSpinner, "dd-MM-yyyy");
        issueDateSpinner.setEditor(issueEditor);
        issueDateSpinner.setPreferredSize(new Dimension(150, 25));

        issuePanel.add(issueLabel);
        issuePanel.add(issueDateSpinner);

        // ===== REMARKS =====
        JPanel remarksPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 35, 5));
        JLabel remarksLabel = new JLabel("Remarks");
        JTextArea remarksArea = new JTextArea(3, 18);
        JScrollPane scrollPane = new JScrollPane(remarksArea);

        remarksPanel.add(remarksLabel);
        remarksPanel.add(scrollPane);
        remarksPanel.add(new JLabel("(Optional)"));

        // ===== BUTTONS =====
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 20));
        JButton cancelBtn = new JButton("Cancel");
        JButton confirmBtn = new JButton("Confirm");

        buttonPanel.add(cancelBtn);
        buttonPanel.add(confirmBtn);

        // ===== LOGOUT =====
        JPanel logoutPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton logoutBtn = new JButton("Log Out");
        logoutPanel.add(logoutBtn);

        // ===== ACTIONS =====
        cancelBtn.addActionListener(e -> {
            new TransactionsFrame().setVisible(true);
            dispose();
        });

        confirmBtn.addActionListener(e -> {

            if (bookCombo.getSelectedIndex() == 0 ||
                authorCombo.getSelectedIndex() == 0 ||
                serialCombo.getSelectedIndex() == 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please fill all mandatory fields.",
                        "Validation Error",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            JOptionPane.showMessageDialog(
                    this,
                    "Book Issued Successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            new TransactionsFrame().setVisible(true);
            dispose();
        });

        logoutBtn.addActionListener(e -> {
            new WelcomeFrame().setVisible(true);
            dispose();
        });

        // ===== ADD ALL =====
        mainPanel.add(heading);
        mainPanel.add(bookPanel);
        mainPanel.add(authorPanel);
        mainPanel.add(serialPanel);
        mainPanel.add(issuePanel);
        mainPanel.add(remarksPanel);
        mainPanel.add(buttonPanel);
        mainPanel.add(logoutPanel);

        add(mainPanel);
    }
}
