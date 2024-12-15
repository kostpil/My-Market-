package gui;

import api.UserDetermine;
import api.User;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {
    private UserDetermine userDetermine;

    public LoginFrame(UserDetermine userDetermine) {
        this.userDetermine = userDetermine;

        // Ρύθμιση παραθύρου
        setTitle("Σύνδεση Χρήστη");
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
        JButton loginButton = new JButton("Σύνδεση");
        JButton cancelButton = new JButton("Ακύρωση");

        // Προσθήκη στοιχείων στο πάνελ
        panel.add(usernameLabel);
        panel.add(usernameField);
        panel.add(passwordLabel);
        panel.add(passwordField);
        panel.add(loginButton);
        panel.add(cancelButton);

        // Ενεργοποίηση κουμπιών
        loginButton.addActionListener(e -> {
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword()).trim();

            User loggedInUser = userDetermine.login(username, password);
            if (loggedInUser != null) {
                JOptionPane.showMessageDialog(this, "Επιτυχής σύνδεση!");
                // Άνοιγμα του κατάλληλου παραθύρου ανάλογα με το ρόλο
                if (loggedInUser.getRole().equalsIgnoreCase("Admin")) {
                    new AdminGUI(userDetermine).setVisible(true);
                } else {
                    new CustomerGUI(userDetermine).setVisible(true);
                }
                dispose();  // Κλείσιμο της φόρμας σύνδεσης
            } else {
                JOptionPane.showMessageDialog(this, "Λανθασμένο username ή password.", "Σφάλμα", JOptionPane.ERROR_MESSAGE);
            }
        });

        cancelButton.addActionListener(e -> {
            dispose();
            new MainFrame(userDetermine).setVisible(true);
        });

        setVisible(true);
    }
}