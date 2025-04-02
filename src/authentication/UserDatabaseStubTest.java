/**
 * seng300_p7_project UserDatabaseStubTest.java
 * Tests the database simulated by a HashMap
 * @author Anna Khoriakova
 * @date April 1, 2025
 * @email anna.khoriakova@ucalgary.ca
 * @version 1.0
 */

package authentication;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class UserDatabaseStubTest {
    private UserDatabaseStub databaseStub;
    private UserDatabaseStub expectedDatabaseStub;
    private List<String> userData;

    @BeforeEach
    void setUp() {
        databaseStub = new UserDatabaseStub(); // Create a new UserDatabaseStub before each test
        expectedDatabaseStub = new UserDatabaseStub(); // Create the expected database stub
        userData = new ArrayList<>(); // Create the array of user data to add to the database
        // Add an email and password to the user data
        userData.add("hello@email.com");
        userData.add("myPassword");
    }

    @Test
    void testDatabaseTypeHashMap() {
        // Test that the database in a UserDatabaseStub is a HashMap
        assertInstanceOf(HashMap.class, databaseStub.getDatabase());
    }

    @Test
    void testAddUser() {
        // Manually put the user data into the database
        expectedDatabaseStub.getDatabase().put("test123", userData);
        databaseStub.addUser("test123", userData); // Use the addUser method to add a user to the database

        // Assert that the expected database is equal to the actual database
        assertEquals(expectedDatabaseStub.getDatabase(), databaseStub.getDatabase());
    }

    @Test
    void testRemoveUserSuccess() {
        UserDatabaseStub expectedDatabaseStub = new UserDatabaseStub(); // Create the expected database stub
        List<String> userData = new ArrayList<>(); // Create the array of user data to add to the database
        // Add an email and password to the user data
        userData.add("hello@email.com");
        userData.add("myPassword");
        // Manually put the user data into the database
        databaseStub.getDatabase().put("test123", userData);
        // Remove the user from the database
        databaseStub.removeUser("test123");

        // Assert that the expected database is equal to the actual database
        assertEquals(expectedDatabaseStub.getDatabase(), databaseStub.getDatabase());
    }

    @Test
    void testRemoveUserFail() {
        // Manually put the user data into the database
        expectedDatabaseStub.addUser("test123", userData);
        databaseStub.addUser("test123", userData);
        // Attempt to remove a user that doesn't exist from the database
        databaseStub.removeUser("hello");

        // Assert that the expected database is equal to the actual database (no user was removed)
        assertEquals(expectedDatabaseStub.getDatabase(), databaseStub.getDatabase());
    }

    @Test
    void testGetUserEmailSuccess() {
        databaseStub.addUser("test123", userData);
        String expectedEmail = userData.getFirst();

        // Assert that the expected email is equal to the actual email from the getUserEmail method
        assertEquals(expectedEmail, databaseStub.getUserEmail("test123"));
    }

    @Test
    void testGetUserEmailFail() {
        databaseStub.addUser("test123", userData);

        /* Assert that the email returned from the getUserEmail method is null when a non-existent username is
        passed in as input
         */
        assertNull(databaseStub.getUserEmail("hello"));
    }

    @Test
    void testGetUserPasswordSuccess() {
        databaseStub.addUser("test123", userData);
        String expectedPassword = userData.get(1);

        // Assert that the expected password is equal to the actual password from the getUserPassword method
        assertEquals(expectedPassword, databaseStub.getUserPassword("test123"));
    }

    @Test
    void testGetUserPasswordFail() {
        databaseStub.addUser("test123", userData);

        /* Assert that the password returned from the getUserPassword method is null when a non-existent username is
        passed in as input
         */
        assertNull(databaseStub.getUserPassword("hello"));
    }

}
