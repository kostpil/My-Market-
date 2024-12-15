package api;

public class User {

    private String username, password, role;
    private String firstName;  // Προσθήκη πρώτου ονόματος
    private String lastName;   // Προσθήκη επωνύμου

    // Κατασκευαστής για την κλάση User
    public User(String username, String password, String role) {
        this.username = username;
        this.password = password;
        this.role = role;
    }

    // Getters και Setters για τα πεδία
    public String getUserName() {
        return username;
    }

    public void setUserName(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    // Getter και Setter για το πρώτο όνομα
    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    // Getter και Setter για το επώνυμο
    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    // Μέθοδος για να ελέγξουμε αν το username και το password είναι σωστά
    public boolean validateCredentials(String password) {
        return this.password.equals(password);
    }
}