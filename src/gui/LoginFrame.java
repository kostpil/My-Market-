package gui;

import api.Admin;
import api.Customer;
import api.User;
import api.UserDetermine;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * LoginFrame: Φόρμα για τη σύνδεση χρηστών.
 */
public class LoginFrame extends JFrame {
    private UserDetermine userDetermine;

    public LoginFrame(UserDetermine userDetermine) {
        this.userDetermine = userDetermine;


        // Ρύθμιση παραθύρου
        setTitle("Σύνδεση Χρήστη");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null); // Τοποθέτηση στο κέντρο της οθόνης

        // Δημιουργία πάνελ
        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));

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

        // Προσθήκη πάνελ στο παράθυρο
        add(panel, BorderLayout.CENTER);

        // Ενεργοποίηση κουμπιών
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = usernameField.getText();
                String password = new String(passwordField.getPassword());

                User user = userDetermine.login(username, password);

                if (user != null) {
                    // Ανάλογα με το ρόλο, ανοίγουμε το κατάλληλο GUI
                    if (user instanceof Admin) {
                        JOptionPane.showMessageDialog(LoginFrame.this, "Καλωσορίσατε, Admin " + user.getUserName());
                        new AdminGUI(userDetermine).setVisible(true);
                    } else if (user instanceof Customer) {
                        JOptionPane.showMessageDialog(LoginFrame.this, "Καλωσορίσατε, Customer " + user.getUserName());
                        new CustomerGUI(userDetermine).setVisible(true);
                    }
                    dispose(); // Κλείσιμο της φόρμας σύνδεσης
                } else {
                    JOptionPane.showMessageDialog(LoginFrame.this, "Λάθος username ή password!", "Σφάλμα", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        cancelButton.addActionListener(e -> dispose());

        setVisible(true);
    }
}