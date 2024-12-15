package gui;

import api.UserDetermine;

import javax.swing.*;
import java.awt.*;


public class MainFrame extends JFrame {
    private UserDetermine userDetermine;

    public MainFrame(UserDetermine userDetermine) {
        this.userDetermine = userDetermine;

        // Ρύθμιση παραθύρου
        setTitle("Login / Register");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Δημιουργία πάνελ
        JPanel panel = new JPanel();
        panel.setLayout(null);
        add(panel);

        // Ετικέτα καλωσορίσματος
        JLabel welcomeLabel = new JLabel("Καλώς ήρθατε!", SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 18));
        welcomeLabel.setBounds(50, 10, 200, 25);
        panel.add(welcomeLabel);

        // Κουμπιά για Login και Register
        JButton loginButton = new JButton("Σύνδεση");
        JButton registerButton = new JButton("Εγγραφή");

        loginButton.setBounds(50, 50, 200, 30);
        registerButton.setBounds(50, 100, 200, 30);

        panel.add(loginButton);
        panel.add(registerButton);

        // Ενεργοποίηση κουμπιών
        loginButton.addActionListener(e -> {
            new LoginFrame(userDetermine);
            dispose();  // Κλείσιμο του παραθύρου Main
        });

        registerButton.addActionListener(e -> {
            new RegisterFrame(userDetermine);
            dispose(); // Κλείσιμο του παραθύρου Main
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        UserDetermine userDetermine = new UserDetermine();
        SwingUtilities.invokeLater(() -> new MainFrame(userDetermine));
    }
}