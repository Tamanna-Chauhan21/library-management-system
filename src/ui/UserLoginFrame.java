package ui;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class UserLoginFrame extends JFrame {

    public UserLoginFrame() {

        setTitle("User Login");
        setSize(400, 250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Library Management System");
        title.setFont(new Font("Arial", Font.BOLD, 14));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 15, 0));

        JPanel userPanel = new JPanel(new FlowLayout());
        JLabel userLabel = new JLabel("User ID");
        JTextField userField = new JTextField(12);
        userPanel.add(userLabel);
        userPanel.add(userField);

        JPanel passPanel = new JPanel(new FlowLayout());
        JLabel passLabel = new JLabel("Password");
        JPasswordField passField = new JPasswordField(12);
        passPanel.add(passLabel);
        passPanel.add(passField);

        JPanel buttonPanel = new JPanel();
        JButton loginBtn = new JButton("Login");
        JButton backBtn = new JButton("Back");

        buttonPanel.add(backBtn);
        buttonPanel.add(loginBtn);

        backBtn.addActionListener(e -> {
            new WelcomeFrame().setVisible(true);
            dispose();
    
        });

        Map<String, String> users = new HashMap<>();
users.put("user1", "123");
users.put("user2", "abc");

loginBtn.addActionListener(e -> {
    String username = userField.getText();
    String password = new String(passField.getPassword());

    if (users.containsKey(username) &&
        users.get(username).equals(password)) {

        new UserHomeFrame().setVisible(true);
        dispose();

    } else {
        JOptionPane.showMessageDialog(this, "Invalid Credentials");
    }
});


        panel.add(title);
        panel.add(userPanel);
        panel.add(passPanel);
        panel.add(buttonPanel);

        add(panel);
    }
}
