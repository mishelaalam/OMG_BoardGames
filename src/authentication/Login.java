package authentication;
import java.util.*;

public class Login {
    private final Map<String, UserProfile> database;

    public Login() {
        this.database = new HashMap<>();
    }

    public boolean authenticate(String username, String password, String email) {
        UserProfile user = database.get(username);

        if (user == null && email == null ) {
            System.out.println("User " + username + ", " + email + " not found");
            return false;
        }

        if (!user.getPassword().equals(password)){
            System.out.println("Wrong password, try again");
            return false;
        }

        else if (!user.getEmail().equals(email)) {
            System.out.println("User " + username + ", " + email + " does not match");
            return false;
        }
        else{
            System.out.println("Login successful");
            return true;
        }
    }

    // Delete user account
    public boolean deleteAccount(String username, String password, String email, EmailServiceStub emailService) {
        UserProfile user = database.get(username);

        if (user.getUsername().equals(username) && user.getPassword().equals(password)
        && user.getEmail().equals(email)) {
            database.remove(username);
            System.out.println("User " + username + " deleted successfully");

            boolean emailConfirm = emailService.sendEmail(username, "Account Delete Confirmation", "Your account has been deleted.");
            return emailConfirm;
        } else{
            System.out.println("The information you provide does not match our database recording. " +
                    "Sorry, we cannot accept your delete account request.");
            return false;
    }

    }

}
