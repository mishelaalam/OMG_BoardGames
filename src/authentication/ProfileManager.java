package authentication;

import utilities.User;

public class ProfileManager {

    public void changeUsername(UserDatabaseStub database, User user, String username) {
        //get username, check if blank
        //check if username is already in database
        //if does not exist then update database and user
        boolean exists = database.checkExistingUsername(username);
        if (!exists) {
            user.setUsername(username);
        } else {
            System.out.println("Username already exists");
        }
    }

    public void changeEmail(UserDatabaseStub database, User user, String email) {
        //enter new email, check if blank
        //check if email already exists in the database
        //create method to find a specific username in database
        //authenticate the new email
        //update database user and database
        boolean exists = database.checkExistingEmail(email);
        if (!exists) {
            user.setEmail(email);
        } else {
            System.out.println("Email already exists");
        }
    }

    public void changePassword(User user, String password) {
        //authenticate user when changing password
        //check if password is valid/is at least 6 characters and not empty
    }

    public void sendConfirmationEmail(String email, String changeType){
        // send confirmation email to users depending on types: username/email/password
    }
}
