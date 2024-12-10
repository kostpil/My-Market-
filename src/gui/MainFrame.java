package gui;

import api.UserDetermine;
import gui.LoginFrame;

import javax.swing.*;

/**
 * MainFrame: Η κύρια φόρμα που εμφανίζει τη φόρμα σύνδεσης.
 */
public class MainFrame extends JFrame {
    private UserDetermine userDetermine;



    public MainFrame(UserDetermine userDetermine) {
        this.userDetermine = userDetermine;

        // Ρύθμιση παραθύρου
        setTitle("Κύρια Εφαρμογή");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Τοποθέτηση στο κέντρο της οθόνης

        // Δημιουργία της φόρμας σύνδεσης
        new LoginFrame(userDetermine);

        // Κάνε το παράθυρο αόρατο καθώς ανοίγει η φόρμα σύνδεσης
        setVisible(false);
    }

    public static void main(String[] args) {
        // Δημιουργία του UserDetermine (API)
        UserDetermine userDetermine = new UserDetermine();

        // Εκκίνηση της MainFrame
        SwingUtilities.invokeLater(() -> {
            new MainFrame(userDetermine);
        });
    }
}