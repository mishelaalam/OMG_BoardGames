//package authentication.AuthenticationManagerTest;
//
//import authentication.AuthenticationManager;
//import authentication.UserDatabaseStub;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.w3c.dom.ls.LSOutput;
//
//import java.io.ByteArrayOutputStream;
//import java.io.PrintStream;
//import java.util.*;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//class AuthenticationManagerTest {
//
//    private AuthenticationManager authManager;
//    private Map<String, Integer> failedAttempts;
//    private TestUserDatabaseStub userDatabase;
//
//    // Inner subclass to access protected methods
//    static class TestUserDatabaseStub extends UserDatabaseStub {
//        protected TestUserDatabaseStub() {
//            super();
//        }
//
//        protected void addUser(String username, List<String> userData) {
//            super.addUser(username, userData);
//        }
//
//        protected String getOnlineStatus(String username) { return super.getOnlineStatus(username);}
//
//    }
//
//    @BeforeEach
//    void setUp() {
//        // Setup fake user information in database
//        userDatabase = new TestUserDatabaseStub();
//        failedAttempts = new HashMap<>();
//
//        // Add test users
//        userDatabase.addUser("Alice", Arrays.asList("alice@email.com", "passwordAlice", "offline") );
//        userDatabase.addUser("Bob", Arrays.asList("bob@email.com", "passwordBob", "offline") );
//
//        authManager = new AuthenticationManager(userDatabase, failedAttempts);
//    }
//
//    @Test
//    void login_successful() {
//        boolean result = authManager.login("Alice", "passwordAlice");
//        assertTrue(result, "Login should succeed with correct credentials");
//        assertEquals("online", userDatabase.getOnlineStatus("Alice"), "User should be marked as online after login");
//    }
//
//    @Test
//    void login_failed_UserNotFound() {
//        boolean result = authManager.login("Eve", "passwordEve");
//        assertFalse(result, "Login should fail for non-existent user");
//    }
//
//    @Test
//    void login_failed_WrongPassword() {
//        boolean result = authManager.login("Alice", "wrongPassword");
//        assertFalse(result, "Login should fail for wrong password");
//    }
//
//    @Test
//    void login_failed_AfterMaxAttempts() {
//        // fail 3 times
//        authManager.login("Alice", "wrongPassword1");
//        authManager.login("Alice", "wrongPassword2");
//        authManager.login("Alice", "wrongPassword3");
//
//        assertFalse(failedAttempts.containsKey("Alice"), "Failed attempts should reset after max attempts");
//    }
//
//    @Test
//    void logout_successful() {
//        authManager.login("Alice", "passwordAlice");
//        assertTrue(authManager.logout("Alice"), "Logout should succeed if user is online");
//        assertEquals("offline", userDatabase.getOnlineStatus("Alice"), "User should be marked as offline after logout");
//    }
//
//    @Test
//    void logout_failed_UserNotOnline() {
//        assertFalse(authManager.logout("Alice"), "Logout should fail if user is already offline");
//    }
//
//    @Test
//    void sendFailLoginNotification_checkIfSend() {
//        ByteArrayOutputStream sampleCase = new ByteArrayOutputStream();
//        PrintStream out = System.out;
//        System.setOut(new PrintStream(sampleCase));
//
//        authManager.sendFailedLoginNotification("nooo@nooooooo.com");
//
//        System.setOut(out);
//
//        String output = sampleCase.toString();
//
//        assertTrue(output.contains("nooo@nooooooo.com"),
//                "Expected same output with correct email address");
//    }
//
//}