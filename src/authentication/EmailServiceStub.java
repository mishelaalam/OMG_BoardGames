package authentication;
import java.util.*;

public class EmailServiceStub {
    private final Map<String, UserProfile> database;

    public EmailServiceStub(Map<String, UserProfile> database) {
        this.database = database;
    }

    public boolean sendEmailUsername(String username, String subject, String message) {

        // Check if their user or email exist in the database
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

    /**
     * Checks if an email address is valid
     * @param email The String email address to validate
     * @return True if the email is valid, false otherwise
     */
    protected static boolean checkValidEmail(String email) {
        return email.contains("@") && email.indexOf("@") == email.lastIndexOf("@");
    }

    /**
     * Sends an email to the given email address
     * @param email The email address of the recipient
     * @param subject The subject of the email
     * @param body The email body
     * @return True if the email was successfully sent, false otherwise
     */
    public static boolean sendEmail(String email, String subject, String body) {
        boolean validEmail = checkValidEmail(email); // Check if the given email is valid

        // If the email is valid, print the email contents and return true
        if (validEmail) {
            System.out.printf("\nEmail Recipient: %s\nSubject: %s\nMessage: %s\nEmail Sent Successfully",
                    email, subject, body);
            return true;
        // If the email is invalid, print that the given email is invalid and return false
        } else {
            System.out.println("Email is invalid");
            return false;
        }
    }
}
