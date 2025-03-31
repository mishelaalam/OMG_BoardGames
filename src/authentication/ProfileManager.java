package authentication;

import utilities.User;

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

    public void changePassword(User user, String newPassword) {
        // authenticate user when changing password
        // check if password is valid/is at least 6 characters and not empty, can't be the same as current password
        // update changes to UserDatabaseStub and User class if new password is valid
        // call sendConfirmationEmail to inform user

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
        sendConfirmationEmail(user.getUsername(), "Password");


    }

    public void sendConfirmationEmail(String email, String changeType){
        // send confirmation email to users depending on types: username/email/password
    }
}
