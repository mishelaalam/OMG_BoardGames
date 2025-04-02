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
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

import java.util.HashMap;

public class UserDatabaseStubTest {
    private UserDatabaseStub databaseStub;

    @BeforeEach
    void setUp() {
        databaseStub = new UserDatabaseStub(); // Create a new UserDatabaseStub before each test
    }

    @Test
    void testDatabaseTypeHashMap() {
        // Test that the database in a UserDatabaseStub is a HashMap
        assertInstanceOf(HashMap.class, databaseStub.getDatabase());
    }

}
