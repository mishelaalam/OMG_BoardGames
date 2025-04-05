package authentication;

import authentication.OTPGeneratorFiles.OTPGenerator;
import matchmaking.MatchRequest;
import matchmaking.eloranking.AbstractELORanking;
import networking.Client;
import networking.Data;
import networking.onlineStatus;
import utilities.User;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import static authentication.EmailServiceStub.sendEmail;

public class AuthenticationManager {

    // Maximum number of login attempts before triggering a notification
    final int MAX_LOGIN_ATTEMPTS = 3;
    private Client client;

    // Map to track the number of failed login attempts for each user
    private final Map<String, Integer> failedAttempts;


    public AuthenticationManager(Client client, Map<String, Integer> failedAttempts) {
        this.client = client;
        this.failedAttempts = failedAttempts;
    }




    /**
     * Attempts to log in a user by verifying their credentials.

     * This method checks if the username exists in the database and verifies the provided password against the stored password.
     * If the login fails, the method tracks the number of failed attempts. If the number exceeds the maximum allowed attempts,
     * the user will be notified via email. After notification, the failed attempts are reset.

     * @param username The username of the user attempting to log in.
     * @param password The password provided by the user to authenticate.
     * @return true if the login is successful (username exists and password matches), otherwise false.
     */
    public boolean login(String username, String password) {
        // check if username exist
        if (!client.getData().getDatabase().containsKey(username)) {
            System.out.println("User " + username + " not found");
            return false;
        }

        // verify credentials
        String storedPassword = (String) client.getData().getDatabase().get(username).get("Password");
        if (storedPassword.equals(password)) {
            System.out.println("Login successful!");
            User user = new User(username, (String) client.getData().getDatabase().get(username).get("Email"), (String) client.getData().getDatabase().get(username).get("Password"), client.getServerIP(), client.getPort(), (ArrayList<AbstractELORanking>) client.getData().getDatabase().get(username).get("Elo"), new HashMap<String, MatchRequest>());
            client.setUser(user);
            user.setOnlinestatus(onlineStatus.ONLINE);
            return true;

        } else {
            // increments and check attempts
            int attempts = failedAttempts.getOrDefault(username, 0) + 1;
            failedAttempts.put(username, attempts);

            if (attempts >= MAX_LOGIN_ATTEMPTS) {
                String email = (String) client.getData().getDatabase().get(username).get("Email");
                notifyOfThreeFailedLogins(email);

                // reset after notifying
                failedAttempts.remove(username);
            }

            System.out.println("Login failed!");
            return false;
        }
    }

    public boolean logout(String username) {
        if (client.getOnlineStatus().equals(onlineStatus.ONLINE)) {
            client.getUser().setOnlinestatus(onlineStatus.OFFLINE);
            client.setUser(null);
            return true;
        }
        return false; // user is not logged in
    }

    public void sendFailedLoginNotification(String email){
        OTPGenerator generator = OTPGenerator.createInstance();
        generator.sendOTP(email);
    }

    /**
     * Sends an email through the email database stub that notifies a user that there have been 3 failed login attempts
     * Sends it to the email associated with the username used in the login attempts
     *
     * @param username
     */
    public void notifyOfThreeFailedLogins(String username) {
        String email = (String) client.getData().getDatabase().get(username).get("Email");

        if (failedAttempts.getOrDefault(username, 0) == MAX_LOGIN_ATTEMPTS) {
            String subject = "Failed login attempts.";
            String body = "There have been 3 failed login attempts on your account.";
            sendEmail(email, subject, body);
        }
    }



}
