package authentication.ProfileManagerTest;

import authentication.ProfileManager;
import authentication.UserDatabaseStub;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import utilities.User;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ProfileManagerTest {
    private ProfileManager profileManager;
    private TestUserDatabaseStub database;
    private User testUser;
    // Inner subclass to access protected methods
    static class TestUserDatabaseStub extends UserDatabaseStub {
        public TestUserDatabaseStub() {
            super();
        }

        public void addUser(String username, List<String> userData) {
            super.addUser(username, userData);
        }

        public void setUserPassword(String username, String newPassword) {
            super.setUserPassword(username, newPassword);
        }

        public String getUserPassword(String username) {
            return super.getUserPassword(username);
        }
    }

    @BeforeEach
    void setUp() {
        database = new TestUserDatabaseStub();
        testUser = new User("testUser", "test@example.com", "oldPassword", null, null, -1, new ArrayList<>());
        database.setUserPassword(testUser.getUsername(), "oldPassword");
        profileManager = new ProfileManager(database);
    }

    @Test
    void changePassword_successful() {
        profileManager.changePassword(testUser, "newPassword123");
        assertEquals("newPassword123", database.getUserPassword(testUser.getUsername()));
    }

    @Test
    void changePassword_userNotFound() {
        User unknownUser = new User("unknown", "unknown@example.com", "password",null, null, -1, new ArrayList<>());
        assertThrows(IllegalArgumentException.class, () -> profileManager.changePassword(unknownUser, "newPassword"),
                "User not found in the database.");
    }

    @Test
    void sendConfirmationEmail() {
    }
}