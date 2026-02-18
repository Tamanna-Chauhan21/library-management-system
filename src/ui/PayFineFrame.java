package ui;

import javax.swing.*;
import java.awt.*;
import java.util.Date;

public class PayFineFrame extends JFrame {

    public PayFineFrame() {

        setTitle("Pay Fine - Library Management System");
        setSize(600, 520);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        // ===== HEADING =====
        JLabel heading = new JLabel("Pay Fine");
        heading.setFont(new Font("Arial", Font.BOLD, 18));
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);
        heading.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0));

        // ===== TEXT FIELDS =====
        JTextField bookField = new JTextField(18);
        JTextField authorField = new JTextField(18);
        JTextField serialField = new JTextField(15);

        JPanel bookPanel = createTextRow("Enter Book Name", bookField);
        JPanel authorPanel = createTextRow("Enter Author", authorField);
        JPanel serialPanel = createTextRow("Serial No", serialField);

        // ===== DATE FIELDS =====
        JPanel issuePanel = createDateRow("Issue Date");
        JPanel returnPanel = createDateRow("Return Date");
        JPanel actualReturnPanel = createDateRow("Actual Return Date");

        // ===== FINE CALCULATED =====
        JPanel finePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 5));
        JLabel fineLabel = new JLabel("Fine Calculated");
        JTextField fineField = new JTextField("0", 10);
        fineField.setEditable(false);

        finePanel.add(fineLabel);
        finePanel.add(fineField);

        // ===== FINE PAID =====
        JPanel paidPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 38, 5));
        JLabel paidLabel = new JLabel("Fine Paid");
        JCheckBox paidCheckBox = new JCheckBox();
        paidPanel.add(paidLabel);
        paidPanel.add(paidCheckBox);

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

    if (bookField.getText().trim().isEmpty() ||
        authorField.getText().trim().isEmpty() ||
        serialField.getText().trim().isEmpty()) {

        JOptionPane.showMessageDialog(
                this,
                "Please make a valid selection.",
                "Validation Error",
                JOptionPane.ERROR_MESSAGE
        );
        return;
    }

    if (!paidCheckBox.isSelected()) {
        JOptionPane.showMessageDialog(
                this,
                "Fine must be marked as paid before completing return.",
                "Fine Not Paid",
                JOptionPane.ERROR_MESSAGE
        );
        return;
    }

    JOptionPane.showMessageDialog(
            this,
            "Fine Paid Successfully. Book Returned!",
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
        mainPanel.add(returnPanel);
        mainPanel.add(actualReturnPanel);
        mainPanel.add(finePanel);
        mainPanel.add(paidPanel);
        mainPanel.add(remarksPanel);
        mainPanel.add(buttonPanel);
        mainPanel.add(logoutPanel);

        add(mainPanel);
    }

    // ===== HELPER METHODS =====

    private JPanel createTextRow(String labelText, JTextField field) {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 5));
        JLabel label = new JLabel(labelText);
        panel.add(label);
        panel.add(field);
        return panel;
    }

    private JPanel createDateRow(String labelText) {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 23, 5));
        JLabel label = new JLabel(labelText);

        SpinnerDateModel model = new SpinnerDateModel(
                new Date(), null, null, java.util.Calendar.DAY_OF_MONTH
        );
        JSpinner spinner = new JSpinner(model);
        JSpinner.DateEditor editor =
                new JSpinner.DateEditor(spinner, "dd-MM-yyyy");
        spinner.setEditor(editor);
        spinner.setPreferredSize(new Dimension(150, 25));

        panel.add(label);
        panel.add(spinner);
        return panel;
    }
}
