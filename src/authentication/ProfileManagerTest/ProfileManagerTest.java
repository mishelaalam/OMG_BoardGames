//package authentication.ProfileManagerTest;
//
//import authentication.ChangeType;
//import authentication.EmailServiceStub;
//import authentication.ProfileManager;
//import authentication.UserDatabaseStub;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import utilities.User;
//
//import java.util.ArrayList;
//import java.util.Arrays;
//import java.util.HashMap;
//import java.util.List;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//class ProfileManagerTest {
//    private ProfileManager profileManager;
//    private TestUserDatabaseStub database;
//    private EmailServiceStub emailService;
//    private User testUser;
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
//        protected void setUserPassword(String username, String newPassword) {
//            super.asetUserPassword(username, newPassword);
//        }
//
//        protected String getUserPassword(String username) {
//            return super.getUserPassword(username);
//        }
//    }
//
//    @BeforeEach
//    void setUp() {
//        database = new TestUserDatabaseStub();
//        emailService = new EmailServiceStub();
//        testUser = new User("testUser", "test@example.com", "oldPassword", "", 0, new ArrayList<>(), new HashMap<>());
//
//        // Add user before setting password to prevent NullPointerException
//        database.addUser(testUser.getUsername(),Arrays.asList(testUser.getEmail(), "oldPassword" ));
//        profileManager = new ProfileManager(database, emailService);
//    }
//
//    @Test
//    void changePassword_successful() {
//        profileManager.changePassword(testUser, "newPassword123");
//        assertEquals("newPassword123", database.getUserPassword(testUser.getUsername()));
//    }
//
//    @Test
//    void changePassword_tooShort() {
//        assertThrows(IllegalArgumentException.class, () -> profileManager.changePassword(testUser, "123"),
//                "Password must be at least 6 characters long.");
//    }
//
//    @Test
//    void changePassword_sameAsOld() {
//        assertThrows(IllegalArgumentException.class, () -> profileManager.changePassword(testUser, "oldPassword"),
//                "New password cannot be the same as the current password.");
//    }
//
//    @Test
//    void sendConfirmationEmail_password() {
//        assertDoesNotThrow(() -> profileManager.sendConfirmationEmail("test@example.com", ChangeType.PASSWORD));
//        assertDoesNotThrow(() -> profileManager.sendConfirmationEmail("test@example.com", ChangeType.EMAIL));
//        assertDoesNotThrow(() -> profileManager.sendConfirmationEmail("test@example.com", ChangeType.USERNAME));
//    }
//
//    @Test
//    void sendConfirmationEmail_invalidType() {
//        assertThrows(IllegalArgumentException.class, () -> profileManager.sendConfirmationEmail("test@example.com", null),
//                "Expected exception for null change type.");
//    }
//
//    @Test
//    void changeUsername_successful() {
//        assertTrue(profileManager.changeUsername(testUser, "newUsername"));
//        assertEquals("newUsername", testUser.getUsername());
//    }
//
//    @Test
//    void changeUsername_alreadyExists() {
//        database.addUser("existingUser", new ArrayList<>());
//        assertFalse(profileManager.changeUsername(testUser, "existingUser"));
//    }
//
//    @Test
//    void changeUsername_nullUsername_throwsException() {
//        assertThrows(NullPointerException.class, () -> profileManager.changeUsername(testUser, null));
//    }
//
//    @Test
//    void changeUsername_emptyUsername_throwsException() {
//        assertThrows(NullPointerException.class, () -> profileManager.changeUsername(testUser, ""));
//    }
//
//    @Test
//    void changeUsername_sameAsOldUsername() {
//        assertFalse(profileManager.changeUsername(testUser, "testUser"));
//    }
//    @Test
//    void changeEmail_successful() {
//        assertTrue(profileManager.changeEmail(testUser, "newemail@example.com"));
//        assertEquals("newemail@example.com", testUser.getEmail());
//    }
//
//    @Test
//    void changeEmail_alreadyExists() {
//        database.addUser("anotherUser", Arrays.asList("existing@example.com", "password"));
//        assertFalse(profileManager.changeEmail(testUser, "existing@example.com"));
//    }
//
//    @Test
//    void changeEmail_nullOrEmpty() {
//        assertThrows(NullPointerException.class, () -> profileManager.changeEmail(testUser, null));
//        assertThrows(NullPointerException.class, () -> profileManager.changeEmail(testUser, ""));
//    }
//
//    @Test
//    void changeEmail_sameAsOldEmail() {
//        assertFalse(profileManager.changeEmail(testUser, "test@example.com"));
//    }
//}