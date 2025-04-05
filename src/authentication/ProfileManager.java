package authentication;

import networking.Client;
import utilities.User;

import static authentication.ChangeType.*;

public class ProfileManager {

    private Client client;
    private final EmailServiceStub emailService;

    public ProfileManager(Client client, EmailServiceStub emailService) {
        this.client =  client;
        this.emailService = emailService;
    }

    /**
     * Changes the username of a user.
     *
     * @param user      The user whose username is to be changed.
     * @param username  The new username.
     *
     * @return true if the username was changed successfully, false if it already exists.
     *
     * @throws NullPointerException if username is null or empty.
     */
    public boolean changeUsername(User user, String username) {
        boolean exists = client.getData().getDatabase().containsKey(username); //throws null pointer exception if empty/null
        if (!exists) {
            client.changeName(username);
            sendConfirmationEmail((String) client.getData().getDatabase().get(username).get("Email"), USERNAME);
            return true;
        } else {
            System.out.println("Username already exists");
            return false;
        }
    }

    /**
     * Changes the email address associated with a user.
     * Assume that the user is already authenticated.
     *
     * @param user      The user whose email is to be changed.
     * @param email     The new email address.
     *
     * @return true if the email was changed successfully, false if it already exists.
     *
     * @throws NullPointerException if email is null or empty.
     */
    public boolean changeEmail(User user, String email) {
        boolean exists = client.checkUserEmail(email); //throws null pointer exception if empty/null, I forgot this was neccessary so we will need to develop a way to do this
        if (!exists) {
            client.changeEmail(email);
            // Send confirmation email
            sendConfirmationEmail(email, EMAIL);
            return true;
        } else {
            System.out.println("Email already exists");
            return false;
        }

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
        String currentPw = (String) client.getData().getDatabase().get(user.getUsername()).get("Password");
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
        client.changePassword(newPassword);

        // Send confirmation email
        sendConfirmationEmail(user.getEmail(), PASSWORD);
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
     * @throws IllegalArgumentException if an invalid is provided.
     */
    public void sendConfirmationEmail(String email, ChangeType changeType) {
        if (changeType == null) {
            throw new IllegalArgumentException("Change type cannot be null.");
        }

        String subject, body;

        switch (changeType) {
            case USERNAME:
                subject = "Username Change Confirmation";
                body = "Your new username has been successfully changed.";
                break;
            case EMAIL:
                subject = "Email Change Confirmation";
                body = "Your email address has been successfully changed.";
                break;
            case PASSWORD:
                subject = "Password Change Confirmation";
                body = "Your password has been successfully changed.";
                break;
            default:
                throw new IllegalArgumentException("Invalid change type.");
        }

        emailService.sendEmail(email, subject, body);
    }
}
