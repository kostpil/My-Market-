package gui;

import api.UserDetermine;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RegisterFrame extends JFrame {
    private UserDetermine userDetermine;

    public RegisterFrame(UserDetermine userDetermine, String role) {
        this.userDetermine = userDetermine;

        // Ρύθμιση παραθύρου
        setTitle("Εγγραφή Χρήστη");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // Δημιουργία πάνελ
        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        add(panel, BorderLayout.CENTER);

        // Ετικέτες και πεδία εισαγωγής
        JLabel usernameLabel = new JLabel("Username:");
        JTextField usernameField = new JTextField();
        JLabel passwordLabel = new JLabel("Password:");
        JPasswordField passwordField = new JPasswordField();

        // Κουμπιά
        JButton registerButton = new JButton("Εγγραφή");
        JButton cancelButton = new JButton("Ακύρωση");

        // Προσθήκη στοιχείων στο πάνελ
        panel.add(usernameLabel);
        panel.add(usernameField);
        panel.add(passwordLabel);
        panel.add(passwordField);
        panel.add(registerButton);
        panel.add(cancelButton);

        // Ενεργοποίηση κουμπιών
        registerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = usernameField.getText();
                String password = new String(passwordField.getPassword());

                // Εγγραφή του νέου χρήστη
                boolean success = userDetermine.registerCustomer(username, password, role);

                if (success) {
                    JOptionPane.showMessageDialog(RegisterFrame.this, "Η εγγραφή ήταν επιτυχής!");
                    dispose();  // Κλείσιμο της φόρμας
                    new LoginFrame(userDetermine);  // Άνοιγμα Login
                } else {
                    JOptionPane.showMessageDialog(RegisterFrame.this, "Το όνομα χρήστη υπάρχει ήδη.");
                }
            }
        });
        cancelButton.addActionListener(e -> dispose());  // Κλείσιμο της φόρμας

        setVisible(true);
    }
}
