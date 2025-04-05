///**
// * seng300_p7_project UserDatabaseStubTest.java
// * Tests the database simulated by a HashMap
// * @author Anna Khoriakova
// * @date April 1, 2025
// * @email anna.khoriakova@ucalgary.ca
// * @version 1.0
// */
//
//package authentication;
//
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//
//import java.util.ArrayList;
//import java.util.HashMap;
//import java.util.List;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//public class UserDatabaseStubTest {
//    private UserDatabaseStub databaseStub;
//    private UserDatabaseStub expectedDatabaseStub;
//    private List<String> userData;
//
//    @BeforeEach
//    void setUp() {
//        databaseStub = new UserDatabaseStub(); // Create a new UserDatabaseStub before each test
//        expectedDatabaseStub = new UserDatabaseStub(); // Create the expected database stub
//        userData = new ArrayList<>(); // Create the array of user data to add to the database
//        // Add an email and password to the user data
//        userData.add("hello@email.com");
//        userData.add("myPassword");
//        databaseStub.addUser("test123", userData); // Use the addUser method to add a user to the database
//    }
//
//    @Test
//    void testDatabaseTypeHashMap() {
//        // Test that the database in a UserDatabaseStub is a HashMap
//        assertInstanceOf(HashMap.class, databaseStub.getDatabase());
//    }
//
//    @Test
//    void testAddUser() {
//        // Manually put the user data into the database
//        expectedDatabaseStub.getDatabase().put("test123", userData);
//
//        // Assert that the expected database is equal to the actual database
//        assertEquals(expectedDatabaseStub.getDatabase(), databaseStub.getDatabase());
//    }
//
//    @Test
//    void testRemoveUserSuccess() {
//        // Remove the user from the database
//        databaseStub.removeUser("test123");
//
//        // Assert that the expected database is equal to the actual database
//        assertEquals(expectedDatabaseStub.getDatabase(), databaseStub.getDatabase());
//    }
//
//    @Test
//    void testRemoveUserFail() {
//        // Use the addUser method to add a user to the expected database
//        expectedDatabaseStub.addUser("test123", userData);
//
//        // Attempt to remove a user that doesn't exist from the database
//        databaseStub.removeUser("hello");
//
//        // Assert that the expected database is equal to the actual database (no user was removed)
//        assertEquals(expectedDatabaseStub.getDatabase(), databaseStub.getDatabase());
//    }
//
//    @Test
//    void testGetUserEmailSuccess() {
//        String expectedEmail = userData.getFirst(); // Retrieve the expected email
//
//        // Assert that the expected email is equal to the actual email from the getUserEmail method
//        assertEquals(expectedEmail, databaseStub.getUserEmail("test123"));
//    }
//
//    @Test
//    void testGetUserEmailFail() {
//        /* Assert that the email returned from the getUserEmail method is null when a nonexistent username is
//        passed in as input
//         */
//        assertNull(databaseStub.getUserEmail("hello"));
//    }
//
//    @Test
//    void testGetUserPasswordSuccess() {
//        String expectedPassword = userData.get(1); // Retrieve the expected password
//
//        // Assert that the expected password is equal to the actual password from the getUserPassword method
//        assertEquals(expectedPassword, databaseStub.getUserPassword("test123"));
//    }
//
//    @Test
//    void testGetUserPasswordFail() {
//        /* Assert that the password returned from the getUserPassword method is null when a nonexistent username is
//        passed in as input
//         */
//        assertNull(databaseStub.getUserPassword("hello"));
//    }
//
//    @Test
//    void testSetUsernameSuccess() {
//        // Use the addUser method to add a user to the expected database
//        List<String> billyUserData = new ArrayList<>();
//        // Add an email and password to the user data
//        billyUserData.add("billy@email.com");
//        billyUserData.add("billyPassword");
//
//        expectedDatabaseStub.addUser("hello", userData); // Represents the expected change in username
//        databaseStub.addUser("Billy", billyUserData); // Add another entry in the test database
//        expectedDatabaseStub.addUser("Billy", billyUserData); // Add another entry in the expected database
//
//        databaseStub.setUsername("test123", "hello"); // Apply the setUsername method
//
//        // Assert that the expected and actual databases are equal after a username change was performed
//        assertEquals(expectedDatabaseStub.getDatabase(), databaseStub.getDatabase());
//    }
//
//    @Test
//    void setUsernameFail() {
//        // Use the addUser method to add a user to the expected database
//        List<String> billyUserData = new ArrayList<>();
//        // Add an email and password to the user data
//        billyUserData.add("billy@email.com");
//        billyUserData.add("billyPassword");
//
//        // Use the addUser method to add a user to the expected database
//        expectedDatabaseStub.addUser("test123", userData);
//        databaseStub.addUser("Billy", billyUserData); // Add another entry in the test database
//        expectedDatabaseStub.addUser("Billy", billyUserData); // Add another entry in the expected database
//
//        // Apply the setUsername method with a nonexistent username
//        databaseStub.setUsername("johnny", "hello");
//
//        // Assert that the expected and actual databases are equal after a username change was unsuccessful
//        assertEquals(expectedDatabaseStub.getDatabase(), databaseStub.getDatabase());
//    }
//
//}
