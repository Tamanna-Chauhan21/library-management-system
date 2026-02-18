package ui;

import javax.swing.*;
import java.awt.*;
import java.util.Date;

public class ReturnBookFrame extends JFrame {

    public ReturnBookFrame() {

        setTitle("Return Book - Library Management System");
        setSize(600, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        // ===== HEADING =====
        JLabel heading = new JLabel("Return Book");
        heading.setFont(new Font("Arial", Font.BOLD, 18));
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);
        heading.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0));

        // ===== BOOK NAME =====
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

        JPanel bookPanel = createComboRow("Book Name", bookCombo);

        // ===== AUTHOR =====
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

        JPanel authorPanel = createComboRow("Author", authorCombo);

        // ===== SERIAL NO =====
        String[] serials = {
                "-- Select Serial --",
                "100A","100B","100C","100D","100E",
                "100F","100G","100H","100I","100J"
        };
        JComboBox<String> serialCombo = new JComboBox<>(serials);

        JPanel serialPanel = createComboRow("Serial No", serialCombo);

        // ===== ISSUE DATE =====
        JPanel issuePanel = createDateRow("Issue Date");

        // ===== RETURN DATE =====
        JPanel returnPanel = createDateRow("Return Date");

        // ===== REMARKS =====
        JPanel remarksPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 35, 5));
        JLabel remarksLabel = new JLabel("Remarks");
        JTextArea remarksArea = new JTextArea(3, 18);
        JScrollPane scrollPane = new JScrollPane(remarksArea);
        remarksPanel.add(remarksLabel);
        remarksPanel.add(scrollPane);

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

            // 🔴 VALIDATION
            if (bookCombo.getSelectedIndex() == 0 ||
                authorCombo.getSelectedIndex() == 0 ||
                serialCombo.getSelectedIndex() == 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please make a valid selection.",
                        "Invalid Input",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            // ✅ ALWAYS GO TO PAY FINE PAGE
            JOptionPane.showMessageDialog(
                    this,
                    "Proceeding to Pay Fine.",
                    "Next Step",
                    JOptionPane.INFORMATION_MESSAGE
            );

            new PayFineFrame().setVisible(true);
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
        mainPanel.add(returnPanel);
        mainPanel.add(remarksPanel);
        mainPanel.add(buttonPanel);
        mainPanel.add(logoutPanel);

        add(mainPanel);
    }

    // ===== HELPER METHODS =====

    private JPanel createComboRow(String labelText, JComboBox<String> combo) {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 5));
        JLabel label = new JLabel(labelText);
        combo.setPreferredSize(new Dimension(220, 25));
        panel.add(label);
        panel.add(combo);
        return panel;
    }

    private JPanel createDateRow(String labelText) {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 23, 5));
        JLabel label = new JLabel(labelText);

        SpinnerDateModel model = new SpinnerDateModel(
                new Date(), null, null, java.util.Calendar.DAY_OF_MONTH
        );
        JSpinner spinner = new JSpinner(model);
        spinner.setEditor(new JSpinner.DateEditor(spinner, "dd-MM-yyyy"));
        spinner.setPreferredSize(new Dimension(150, 25));

        panel.add(label);
        panel.add(spinner);
        return panel;
    }
}
