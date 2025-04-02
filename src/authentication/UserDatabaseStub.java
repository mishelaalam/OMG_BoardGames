/**
 * seng300_p7_project UserDatabaseStub.java
 * Uses a HashMap to simulate a database
 * @author Anna Khoriakova
 * @date March 15, 2025
 * @email anna.khoriakova@ucalgary.ca
 * @version 1.0
 */

package authentication;
import java.util.*;

public class UserDatabaseStub {
    /* Map represents the database with a String username key and List of String values:
       - First index of List represents the user email
       - Second index of list represents the user password
     */
    private final Map<String, List<String>> database;

    protected UserDatabaseStub() {
        database = new HashMap<>();
    }

    /**
     * Adds a user to the database
     * @param username The user's username
     * @param userData The user information List containing the user's email at index one, and the
     *                 user's password at index two
     */
    protected void addUser(String username, List<String> userData) {
        database.put(username, userData);
        System.out.println("User " + username + " has been added to the database.");
    }

    /**
     * Removes a user from the database
     * @param username The user's username
     */
    protected void removeUser(String username) {
        database.remove(username); // Removes the entry with the key represented by the given username
        System.out.println("User " + username + " has been removed from the database.");
    }

    /**
     * Retrieves a user's email
     * @param username The user's username
     * @return String representing the email associated with the given username
     */
    protected String getUserEmail(String username) {
        return database.get(username).getFirst();
    }

    /**
     * Retrieves a user's password
     * @param username The user's password
     * @return String representing the password associated with the given username
     */
    protected String getUserPassword(String username) {
        return database.get(username).get(1);
    }
    /**
     * Checks the database against the user inputted email for matching strings
     * @param email
     * @return true if the email is already associated with another account, false if otherwise
     */
    protected boolean checkExistingEmail(String email) {
        if (email == null || email.isEmpty()) {
            throw new NullPointerException("Email cannot be null or empty.");
        }
        for (List<String> userData : database.values()) {
            if (!userData.isEmpty() && userData.get(0).equals(email)) {
                return true; // Email exists
            }
        }
        return false; // Email does not exist
    }

    /**
     * Checks the database against user inputted username for matching strings
     * @param username
     * @return true if username is already being used by another account, false if otherwise
     */
    protected boolean checkExistingUsername(String username) {
        if (username == null || username.isEmpty()) {
            throw new NullPointerException("Username cannot be null or empty.");
        } else return database.containsKey(username);
    }

    protected void setUsername(String username, String newUsername) {
        database.replace(newUsername, database.get(username)); // Replace the original username key with the provided one
        System.out.println("Username successfully set to " + newUsername);
    }

    /**
     * Set a user's email
     * @param username The user's username
     * @param newEmail The user's new email
     */
    protected void setUserEmail(String username, String newEmail) {
        database.get(username).set(0, newEmail);
        System.out.println("Email successfully set to " + newEmail);
    }

    /**
     * Set a user's password
     * @param username The user's username
     * @param newPassword The user's new password
     */
    protected void setUserPassword(String username, String newPassword) {
        database.get(username).set(1, newPassword);
        System.out.println("Password successfully set to " + newPassword);
    }


    /**
     * Retrieves the user authentication database
     * @return The database of users
     */
    protected Map<String, List<String>> getDatabase() {
        return this.database;
    }
}
