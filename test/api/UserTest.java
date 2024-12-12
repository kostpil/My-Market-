package api;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class UserTest {

    private User user;

    @BeforeEach
    public void setUp() {
        // Δημιουργία ενός νέου χρήστη για κάθε test
        user = new User("testUser", "testPass", "Customer");
    }

    @Test
    public void testGetters() {
        assertEquals("testUser", user.getUserName(), "Το username πρέπει να είναι 'testUser'.");
        assertEquals("testPass", user.getPassword(), "Το password πρέπει να είναι 'testPass'.");
        assertEquals("Customer", user.getRole(), "Ο ρόλος πρέπει να είναι 'Customer'.");
    }

    @Test
    public void testSetters() {
        user.setUserName("newUser");
        user.setPassword("newPass");
        user.setRole("Admin");

        assertEquals("newUser", user.getUserName(), "Το username πρέπει να είναι 'newUser'.");
        assertEquals("newPass", user.getPassword(), "Το password πρέπει να είναι 'newPass'.");
        assertEquals("Admin", user.getRole(), "Ο ρόλος πρέπει να είναι 'Admin'.");
    }

    @Test
    public void testCheckGivenInformationValid() {
        boolean result = user.CheckGivenInformation("testUser", "testPass");
        assertTrue(result, "Οι πληροφορίες είναι σωστές, πρέπει να επιστρέφεται true.");
    }

    @Test
    public void testCheckGivenInformationInvalidUsername() {
        boolean result = user.CheckGivenInformation("wrongUser", "testPass");
        assertFalse(result, "Το username είναι λάθος, πρέπει να επιστρέφεται false.");
    }

    @Test
    public void testCheckGivenInformationInvalidPassword() {
        boolean result = user.CheckGivenInformation("testUser", "wrongPass");
        assertFalse(result, "Το password είναι λάθος, πρέπει να επιστρέφεται false.");
    }

    @Test
    public void testValidateCredentialsValid() {
        boolean result = user.validateCredentials("testPass");
        assertTrue(result, "Το password είναι σωστό, πρέπει να επιστρέφεται true.");
    }

    @Test
    public void testValidateCredentialsInvalid() {
        boolean result = user.validateCredentials("wrongPass");
        assertFalse(result, "Το password είναι λάθος, πρέπει να επιστρέφεται false.");
    }
}
