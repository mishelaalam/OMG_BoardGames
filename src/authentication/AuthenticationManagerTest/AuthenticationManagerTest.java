package authentication.AuthenticationManagerTest;

import authentication.AuthenticationManager;
import authentication.UserDatabaseStub;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.*;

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
}