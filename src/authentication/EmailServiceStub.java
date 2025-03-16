package authentication;
import java.util.*;

public class EmailServiceStub {
    private final Map<String, UserProfile> database;

    public EmailServiceStub(database) {
        this.database = new HashMap<>();
    }

    public boolean sendEmail(String username, String subject, String message) {

        // Check if ther user or email exist in the database
        UserProfile user = database.get(username);
        if (user == null) {
            System.out.println("User " + username + " not found");
            return false;
        }

        String email = user.getEmail();
        if (email == null || email.isEmpty()) {
            System.out.println("No email address found");
            return false;
        }

        else{
            System.out.println("Sending email to " + email);
            System.out.println("Subject: " + subject);
            System.out.println("Message: " + message);
            System.out.println("Email sent successfully.");
            return true;
        }
    }
}