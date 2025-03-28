package authentication;

import java.util.List;
import java.util.Map;

public class UserProfile {

    /**
     * Checks the database against the user inputted email for matching strings
     * @param email
     * @param database
     * @return true if the email is already associated with another account, false if otherwise
     */
    private boolean checkExistingEmail(String email, Map<String, List<String>> database) {
        if (email == null || email.isEmpty()) {
            throw new NullPointerException("Email cannot be null or empty.");
        } else if (database.containsValue(email)) {
            String matchFoundMessage = "This email is already in use by another account.";
            return true;
        } else {
            return false;
        }
    }

    /**
     * Checks the database against user inputted username for matching strings
     * @param username
     * @param database
     * @return true if username is already being used by another account, false if otherwise
     */
    private boolean checkExistingUsername(String username, Map<String, List<String>> database) {
        if (username == null || username.isEmpty()) {
            throw new NullPointerException("Username cannot be null or empty.");
        } else if (database.containsValue(username)) {
            String matchFoundMessage = "This username is already in use by another account.";
            return true;
        } else {
            return false;
        }
    }

}
