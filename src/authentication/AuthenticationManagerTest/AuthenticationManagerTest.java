package authentication.AuthenticationManagerTest;

import authentication.AuthenticationManager;
import authentication.UserDatabaseStub;
import org.junit.jupiter.api.BeforeEach;

import java.util.Map;

class AuthenticationManagerTest {

    private AuthenticationManager authManager;
    private Map<String, Integer> failedAttempts;

    // Inner subclass to access protected constructor
    static class TestUserDatabaseStub extends UserDatabaseStub {
        public TestUserDatabaseStub() {
            super();
        }
    }

    @BeforeEach
    void setUp() {
        // Setup fake user information in database
        UserDatabaseStub userDatabase = new TestUserDatabaseStub();
    }
}