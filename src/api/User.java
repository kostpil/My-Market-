package api;

/**
 * Η κλάση User αντιπροσωπεύει έναν χρήστη του συστήματος.
 * Περιλαμβάνει πληροφορίες όπως όνομα χρήστη, κωδικό πρόσβασης, ρόλο, όνομα και επώνυμο.
 */
public class User {

    private String username;
    private String password;
    private String role;
    private String firstName;  // Πρώτο όνομα του χρήστη
    private String lastName;   // Επώνυμο του χρήστη

    /**
     * Κατασκευαστής για την κλάση User.
     * @param username Το όνομα χρήστη.
     * @param password Ο κωδικός πρόσβασης.
     * @param role Ο ρόλος του χρήστη (π.χ., "admin", "user").
     */
    public User(String username, String password, String role) {
        this.username = username;
        this.password = password;
        this.role = role;
    }

    /**
     * Επιστρέφει το όνομα χρήστη.
     * @return Το όνομα χρήστη.
     */
    public String getUserName () {
        return username;
    }

    /**
     * Ορίζει το όνομα χρήστη.
     * @param username Το νέο όνομα χρήστη.
     */
    public void setUserName (String username) {
        this.username = username;
    }

    /**
     * Επιστρέφει τον κωδικό πρόσβασης.
     * @return Ο κωδικός πρόσβασης.
     */
    public String getPassword () {
        return password;
    }

    /**
     * Ορίζει τον κωδικό πρόσβασης.
     * @param password Ο νέος κωδικός πρόσβασης.
     */
    public void setPassword (String password) {
        this.password = password;
    }

    /**
     * Επιστρέφει τον ρόλο του χρήστη.
     * @return Ο ρόλος του χρήστη.
     */
    public String getRole () {
        return role;
    }

    /**
     * Ορίζει τον ρόλο του χρήστη.
     * @param role Ο νέος ρόλος του χρήστη.
     */
    public void setRole (String role) {
        this.role = role;
    }

    /**
     * Επιστρέφει το πρώτο όνομα του χρήστη.
     * @return Το πρώτο όνομα.
     */
    public String getFirstName () {
        return firstName;
    }

    /**
     * Ορίζει το πρώτο όνομα του χρήστη.
     * @param firstName Το νέο πρώτο όνομα.
     */
    public void setFirstName (String firstName) {
        this.firstName = firstName;
    }

    /**
     * Επιστρέφει το επώνυμο του χρήστη.
     * @return Το επώνυμο.
     */
    public String getLastName () {
        return lastName;
    }

    /**
     * Ορίζει το επώνυμο του χρήστη.
     * @param lastName Το νέο επώνυμο.
     */
    public void setLastName (String lastName) {
        this.lastName = lastName;
    }

    /**
     * Επαληθεύει αν ο παρεχόμενος κωδικός πρόσβασης είναι σωστός.
     * @param password Ο κωδικός πρόσβασης προς επαλήθευση.
     * @return true αν ο κωδικός είναι σωστός, αλλιώς false.
     */
    public boolean validateCredentials (String password) {
        return this.password.equals(password);
    }
}