package authentication;
import java.util.*;

public class Login {
    private final Map<String, UserProfile> database;

    public Login() {
        this.database = new HashMap<>();
    }

    public boolean authenticate(String username, String password) {
        UserProfile user = database.get(username);

        if (user == null) {
            System.out.println("User " + username + " not found");
            return false;
        }

        if (!user.getPassword().equals(password)){
            System.out.println("Wrong password, try again");
            return false;
        }

        else{
            System.out.println("Login successful");
            return true;
        }
    }

    // Delete user account
    public boolean deleteAccount(String username, String password, EmailServiceStub emailService) {
        UserProfile user = database.get(username);

        database.remove(username);
        System.out.println("User " + username + " deleted successfully");

        boolean  emailConfirm = emailService.sendEmail(username, "Account Delete Confirmation", "Your account has been deleted.");
        return true;

    }
}
