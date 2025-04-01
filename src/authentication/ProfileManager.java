package authentication;

import utilities.User;

public class ProfileManager {

    /**
     * Changes the username of a user.
     *
     * @param database The UserDatabaseStub containing all users.
     * @param user      The user whose username is to be changed.
     * @param username  The new username.
     *
     * @return true if the username was changed successfully, false if it already exists.
     *
     * @throws NullPointerException if username is null or empty.
     */
    public boolean changeUsername(UserDatabaseStub database, User user, String username) {
        boolean exists = database.checkExistingUsername(username); //throws null pointer exception if empty/null
        if (!exists) {
            user.setUsername(username);
            database.setUsername(user.getUsername(), username);
            return true;
        } else {
            System.out.println("Username already exists");
            return false;
        }
    }

    /**
     * Changes the email address associated with a user.
     *
     * @param database The UserDatabaseStub containing all users.
     * @param user      The user whose email is to be changed.
     * @param email     The new email address.
     *
     * @return true if the email was changed successfully, false if it already exists.
     *
     * @throws NullPointerException if email is null or empty.
     */
    public boolean changeEmail(UserDatabaseStub database, User user, String email) {
        boolean exists = database.checkExistingEmail(email); //throws null pointer exception if empty/null
        if (!exists) {
            //authenticate the new email
            user.setEmail(email);
            database.setUserEmail(user.getUsername(), email);
            return true;
        } else {
            System.out.println("Email already exists");
            return false;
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
