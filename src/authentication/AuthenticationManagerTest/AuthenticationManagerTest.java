package authentication.AuthenticationManagerTest;

import authentication.AuthenticationManager;
import authentication.UserDatabaseStub;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.w3c.dom.ls.LSOutput;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.*;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AuthenticationManagerTest {

    private AuthenticationManager authManager;
    private Map<String, Integer> failedAttempts;
    private TestUserDatabaseStub userDatabase;

    // Inner subclass to access protected methods
    /* This is a bit messy, as all tests won't be in the same package as Database. I feel like there might be a
       better way to handle this. I'll update once I come up with a cleaner way.
     */
    static class TestUserDatabaseStub extends UserDatabaseStub {
        public TestUserDatabaseStub() {
            super();
        }

        public void addUser(String username, List<String> userData) {
            super.addUser(username, userData);
        }
    }

    @BeforeEach
    void setUp() {
        // Setup fake user information in database
        userDatabase = new TestUserDatabaseStub();
        failedAttempts = new HashMap<>();

        // Add test users
        userDatabase.addUser("Alice", Arrays.asList("alice@email.com", "passwordAlice") );
        userDatabase.addUser("Bob", Arrays.asList("bob@email.com", "passwordBob") );

        authManager = new AuthenticationManager(userDatabase, failedAttempts);
    }

    @Test
    void login_successful() {
        boolean result = authManager.login("Alice", "passwordAlice");
        assertTrue(result, "Login should succeed with correct credentials");
    }

    @Test
    void login_failed_UserNotFound() {
        boolean result = authManager.login("Eve", "passwordEve");
        assertFalse(result, "Login should fail for non-existent user");
    }

    @Test
    void login_failed_WrongPassword() {
        boolean result = authManager.login("Alice", "wrongPassword");
        assertFalse(result, "Login should fail for wrong password");
    }

    @Test
    void login_failed_AfterMaxAttempts() {
        // fail 3 times
        authManager.login("Alice", "wrongPassword1");
        authManager.login("Alice", "wrongPassword2");
        authManager.login("Alice", "wrongPassword3");

        assertFalse(failedAttempts.containsKey("Alice"), "Failed attempts should reset after max attempts");
    }

    @Test
    void sendFailLoginNotification_checkIfSend() {
        ByteArrayOutputStream sampleCase = new ByteArrayOutputStream();
        PrintStream out = System.out;
        System.setOut(new PrintStream(sampleCase));

        authManager.sendFailedLoginNotification("nooo@nooooooo.com");

        System.setOut(out);

        String output = sampleCase.toString();

        assertTrue(output.contains("nooo@nooooooo.com"),
                "Expected same output with correct email address");
    }

}