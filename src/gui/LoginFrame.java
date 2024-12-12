package gui;

import api.UserDetermine;
import api.User;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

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
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = usernameField.getText();
                String password = new String(passwordField.getPassword());

                User user = userDetermine.login(username, password);
                if (user != null) {
                    JOptionPane.showMessageDialog(LoginFrame.this, "Καλώς ήρθατε, " + username);
                    dispose();  // Κλείσιμο της φόρμας σύνδεσης

                    // Ανάλογα με τον τύπο χρήστη, ανοίγουμε το AdminGUI ή το CustomerGUI
                    if ("Admin".equals(user.getRole())) {
                        new AdminGUI(userDetermine);  // Άνοιγμα Admin Panel
                    } else if ("Customer".equals(user.getRole())) {
                        new CustomerGUI(userDetermine);  // Άνοιγμα Customer Panel
                    }
                } else {
                    JOptionPane.showMessageDialog(LoginFrame.this, "Λάθος username ή password!", "Σφάλμα", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        cancelButton.addActionListener(e -> dispose());  // Κλείσιμο της φόρμας

        setVisible(true);
    }
}