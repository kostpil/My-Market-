package gui;

import api.UserDetermine;
import javax.swing.*;
import java.awt.*;

public class RegisterFrame extends JFrame {
    public RegisterFrame(UserDetermine userDetermine) {
        setTitle("Εγγραφή Πελάτη");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        add(panel);

        JLabel firstNameLabel = new JLabel("Όνομα:");
        JTextField firstNameField = new JTextField();

        JLabel lastNameLabel = new JLabel("Επίθετο:");
        JTextField lastNameField = new JTextField();

        JLabel usernameLabel = new JLabel("Username:");
        JTextField usernameField = new JTextField();

        JLabel passwordLabel = new JLabel("Password:");
        JPasswordField passwordField = new JPasswordField();

        JButton registerButton = new JButton("Εγγραφή");
        JButton cancelButton = new JButton("Ακύρωση");

        panel.add(firstNameLabel);
        panel.add(firstNameField);
        panel.add(lastNameLabel);
        panel.add(lastNameField);
        panel.add(usernameLabel);
        panel.add(usernameField);
        panel.add(passwordLabel);
        panel.add(passwordField);
        panel.add(registerButton);
        panel.add(cancelButton);

        registerButton.addActionListener(e -> {
            String firstName = firstNameField.getText().trim();
            String lastName = lastNameField.getText().trim();
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword()).trim();

            if (firstName.isEmpty() || lastName.isEmpty() || username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Όλα τα πεδία είναι υποχρεωτικά!", "Σφάλμα", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (userDetermine.registerCustomer(firstName, lastName, username, password)) {
                JOptionPane.showMessageDialog(this, "Η εγγραφή ήταν επιτυχής!");
                dispose();
                new MainFrame(userDetermine).setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "Το όνομα χρήστη υπάρχει ήδη!", "Σφάλμα", JOptionPane.ERROR_MESSAGE);
            }
        });

        cancelButton.addActionListener(e -> {
            dispose();
            new MainFrame(userDetermine).setVisible(true);
        });

        setVisible(true);
    }
}