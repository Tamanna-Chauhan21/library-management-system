package ui;

import javax.swing.*;
import java.awt.*;

public class CheckAvailabilityFrame extends JFrame {

    public CheckAvailabilityFrame() {

        setTitle("Check Book Availability");
        setSize(500, 350);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // ===== HEADING =====
        JLabel heading = new JLabel("Check Book Availability");
        heading.setFont(new Font("Arial", Font.BOLD, 16));
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);
        heading.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0));

        // ===== BOOK NAME =====
        JPanel bookPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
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
        JPanel authorPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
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

        // ===== BUTTONS =====
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
        JButton checkBtn = new JButton("Check Availability");
        JButton backBtn = new JButton("Back");

        buttonPanel.add(backBtn);
        buttonPanel.add(checkBtn);

        // ===== ACTIONS =====
        checkBtn.addActionListener(e -> {

            String book = (String) bookCombo.getSelectedItem();
            String author = (String) authorCombo.getSelectedItem();

            // Validation
            if (book.equals("-- Select Book --") ||
                author.equals("-- Select Author --")) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please select a valid Book and Author.",
                        "Invalid Selection",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            // Temporary availability result
            JOptionPane.showMessageDialog(
                    this,
                    "Book: " + book +
                    "\nAuthor: " + author +
                    "\n\nStatus: Available",
                    "Availability Status",
                    JOptionPane.INFORMATION_MESSAGE
            );
        });

        backBtn.addActionListener(e -> {
            new TransactionsFrame().setVisible(true);
            dispose();
        });

        // ===== ADD COMPONENTS =====
        mainPanel.add(heading);
        mainPanel.add(bookPanel);
        mainPanel.add(authorPanel);
        mainPanel.add(buttonPanel);

        add(mainPanel);
    }
}
