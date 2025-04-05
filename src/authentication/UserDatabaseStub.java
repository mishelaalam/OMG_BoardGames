///**
// * seng300_p7_project UserDatabaseStub.java
// * Uses a HashMap to simulate a database
// * @author Anna Khoriakova
// * @date March 31, 2025
// * @email anna.khoriakova@ucalgary.ca
// * @version 1.1
// */
//
//package authentication;
//import java.util.*;
//
//public class UserDatabaseStub {
//    /* Map represents the database with a String username key and List of String values:
//       - First index of List represents the user email
//       - Second index of list represents the user password
//     */
//    private final Map<String, List<String>> database;
//
//    protected UserDatabaseStub() {
//        database = new HashMap<>();
//    }
//
//    /**
//     * Adds a user to the database
//     * @param username The user's username
//     * @param userData The user information List containing the user's email at index one, and the
//     *                 user's password at index two, and online status at index three
//     */
//    protected void addUser(String username, List<String> userData) {
//        database.put(username, userData);
//        System.out.println("User " + username + " has been added to the database");
//    }
//
//    /**
//     * Removes a user from the database
//     * @param username The user's username
//     */
//    protected void removeUser(String username) {
//        // If the username exists in the database, remove the user
//        if (database.containsKey(username)) {
//            database.remove(username); // Removes the entry with the key represented by the given username
//            System.out.println("User " + username + " has been removed from the database");
//        } else
//            System.out.println("User " + username + " does not exist in the database");
//    }
//
//    /**
//     * Retrieves a user's email
//     * @param username The user's username
//     * @return String representing the email associated with the given username, null if the username does not
//     *         exist in the database
//     */
//    protected String getUserEmail(String username) {
//        // If the username exists in the database, return the email associated with the username
//        if (database.containsKey(username))
//            return database.get(username).getFirst();
//        // If the username does not exist in the database, return null
//        else
//            return null;
//    }
//
//    /**
//     * Retrieves a user's password
//     * @param username The user's password
//     * @return String representing the password associated with the given username, null if the username does not
//     *         exist in the database
//     */
//    protected String getUserPassword(String username) {
//        // If the username exists in the database, return the password associated with the username
//        if (database.containsKey(username))
//            return database.get(username).get(1);
//        // If the username does not exist in the database, return null
//        else
//            return null;
//    }
//    /**
//     * Checks the database against the user inputted email for matching strings
//     * @param email
//     * @return true if the email is already associated with another account, false if otherwise
//     */
//    protected boolean checkExistingEmail(String email) {
//        if (email == null || email.isEmpty()) {
//            throw new NullPointerException("Email cannot be null or empty.");
//        }
//        for (List<String> userData : database.values()) {
//            if (!userData.isEmpty() && userData.get(0).equals(email)) {
//                return true; // Email exists
//            }
//        }
//        return false; // Email does not exist
//    }
//
//    /**
//     * Checks the database against user inputted username for matching strings
//     * @param username
//     * @return true if username is already being used by another account, false if otherwise
//     */
//    protected boolean checkExistingUsername(String username) {
//        if (username == null || username.isEmpty()) {
//            throw new NullPointerException("Username cannot be null or empty.");
//        } else return database.containsKey(username);
//    }
//
//    protected void setUsername(String username, String newUsername) {
//        /* If the username exists in the database, put the new username with the value corresponding to the
//        previous username, and remove the entry with the previous username
//         */
//        if (database.containsKey(username)) {
//            // Put a new entry with the new username and value of the previous username into the database
//            database.put(newUsername, database.get(username));
//            database.remove(username); // Remove the entry with the previous username key from the database
//            System.out.println("Username successfully set to " + newUsername);
//        } else
//            System.out.println("User " + username + " does not exist in the database");
//    }
//
//    /**
//     * Set a user's email
//     * @param username The user's username
//     * @param newEmail The user's new email
//     */
//    protected void setUserEmail(String username, String newEmail) {
//        // If the username exists in the database, set the user's email to the new email provided
//        if (database.containsKey(username)) {
//            database.get(username).set(0, newEmail);
//            System.out.println("Email successfully set to " + newEmail);
//        } else
//            System.out.println("User " + username + " does not exist in the database");
//    }
//
//    /**
//     * Set a user's password
//     * @param username The user's username
//     * @param newPassword The user's new password
//     */
//    protected void setUserPassword(String username, String newPassword) {
//        // If the username exists in the database, set the user's password to the new password provided
//        if (database.containsKey(username)) {
//            database.get(username).set(1, newPassword);
//            System.out.println("Password successfully set to " + newPassword);
//        } else
//            System.out.println("User " + username + " does not exist in the database");
//    }
//
//
//    /**
//     * Retrieves the user authentication database
//     * @return The database of users
//     */
//    protected Map<String, List<String>> getDatabase() {
//        return this.database;
//    }
//
//    /**
//     * Retrieves the online status for a user
//     * @param username The username of the user whose online status is to be retrieved.
//     * @return The online status of the user, or null if the user does not exist in the database.
//     */
//    protected String getOnlineStatus(String username) {
//        // If the username exists in the database, return the online status associated with the username
//        if (database.containsKey(username)) {
//            System.out.println("Online status successfully retrieved");
//            return database.get(username).get(2);
//            // If the username does not exist in the database, return null
//        } else {
//            System.out.println("User " + username + " does not exist in the database");
//            return null;
//        }
//    }
//
//    /**
//     * Sets the online status for a user, will include online, offline, away, busy
//     *
//     * @param username The username of the user whose online status is to be set.
//     * @param status The new online status to be set for the user.
//     * @return The status that was set if the user exists in the database, otherwise null.
//     */
//    protected String setOnlineStatus(String username, String status) {
//        // If the username exists in the database, set the online status to the status provided
//        if (database.containsKey(username)) {
//            database.get(username).set(2, status);
//            System.out.println("Online status successfully set to " + status);
//            return status;
//        } else {
//            System.out.println("User " + username + " does not exist in the database");
//            return null;
//        }
//    }
//}
