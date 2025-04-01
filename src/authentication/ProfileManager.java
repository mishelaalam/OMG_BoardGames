package authentication;

import utilities.User;

import static authentication.ChangeType.EMAIL;
import static authentication.ChangeType.PASSWORD;

public class ProfileManager {

    private final UserDatabaseStub database;

    public ProfileManager(UserDatabaseStub database) {
        this.database = database;
    }

    public void changeUsername(User user, String username) {
        //get username, check if blank
        //check if username is already in database
        //create method to find a specific username in database
    }

    public void changeEmail(User user, String email) {
        //enter new email, check if blank
        //check if email already exists in the database
        //create method to find a specific username in database
        //authenticate the new email
        //update database user and database
    }

    /**
     * Changes the password of the specified user after authentication and validation.
     * @param user        The user whose password is being changed.
     * @param newPassword The new password to be set.
     *
     * @throws IllegalArgumentException if the user does not exist, the password is invalid,
     *                                  or the new password is the same as the current password.
     */
    public void changePassword(User user, String newPassword) {
        // Authenticate user
        String currentPw = database.getUserPassword(user.getUsername());
        if (currentPw == null) {
            throw new IllegalArgumentException("User not found in the database.");
        }

        // Validate new password
        if (newPassword.isEmpty()|| newPassword.length() < 6) {
            throw new IllegalArgumentException("Password must be at least " + 6 + " characters long.");
        }

        if (newPassword.equals(currentPw)) {
            throw new IllegalArgumentException("New password cannot be the same as the current password.");
        }

        // Update password in User class and UserDatabaseStub
        user.setPassword(newPassword);
        database.setUserPassword(user.getUsername(), newPassword);

        // Send confirmation email
        sendConfirmationEmail(user.getUsername(), PASSWORD);
    }

    /**
     * Sends a confirmation email to the user based on the type of account change.
     *This method notifies the user when they change their username, email, or password.
     * The email content is determined by the specified {@link ChangeType}.
     *
     * @param email      The email address of the user receiving the confirmation.
     * @param changeType The type of change that triggered the confirmation email
     *                   (USERNAME, EMAIL, or PASSWORD).
     *
     * @throws IllegalArgumentException if an invalid {@link ChangeType} is provided.
     */
    public void sendConfirmationEmail(String email, ChangeType changeType) {
        if (changeType == null) {
            throw new IllegalArgumentException("Change type cannot be null.");
        }

        switch (changeType) {
            case USERNAME:
                System.out.println("Confirmation email sent for username change to: " + email);
                break;
            case EMAIL:
                System.out.println("Confirmation email sent for email change to: " + email);
                break;
            case PASSWORD:
                System.out.println("Confirmation email sent for password change to: " + email);
                break;
            default:
                throw new IllegalArgumentException("Invalid change type.");
        }
    }
}
