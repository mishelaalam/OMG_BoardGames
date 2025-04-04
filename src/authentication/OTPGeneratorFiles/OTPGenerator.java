package authentication.OTPGeneratorFiles;
import authentication.EmailServiceStub;

import java.util.*;
import java.security.SecureRandom;

public class OTPGenerator {
    private StringBuilder otp;
    OTPGenerator() {
        this.otp = new StringBuilder(); // Create a StringBuilder for generating the OTP
    }

    /**
     * Generates a 5-digit one-time password for 2FA
     * @return A string representing the one time password
     */
    public static OTPGenerator createInstance(){
        return new OTPGenerator();
    }

    protected String generateOTP() {
        int otpLength = 5; // Defines the length of the OTP

        // Defines the characters that can be used to generate the OTP
        String validCharacters = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ";

        /* Use SecureRandom for generating random numbers, since it produces unpredictable values and
        seeds itself using random data from the operating system, which allows for a secure source of entropy
         */
        SecureRandom secureRandom = new SecureRandom();

        /* Use SecureRandom to obtain a random index number bounded by the length of validCharacters. This
        index is then used to obtain the corresponding character in the validCharacters string. This randomly chosen
        character is appended to the OTP string
         */
        for (int i = 0; i < otpLength; i++)
            otp.append(validCharacters.charAt(secureRandom.nextInt(validCharacters.length())));

        return otp.toString(); // Return the generated one-time password
    }

    /**
     * Generates a one-time password using generateOTP() and sends it to the user
     * @param email The email address of the user
     * @return True if the one-time password is successfully sent, false otherwise
     */
    public boolean sendOTP(String email) {
        otp = new StringBuilder(generateOTP()); // Generate one-time password
        // Create email subject and body
        String subject = "Online Multiplayer Board Game Verification Code";
        String body = "Enter the following one-time password in your browser: " + otp;
        if (!email.contains("@"))
            // TODO: Temporary adjustment, will be implemented by email service stub
            return false;
        // Send the generate one-time password to the user. True if the one-time password is successfully sent, false otherwise
        return EmailServiceStub.sendEmail(email, subject, body);
    }

    /**
     * Verifies the one-time password provided by the user to the expected one-time password generated
     * @param userInput The one-time password entered by the user
     * @return True if the user's one-time password matches the expected one-time password, false otherwise
     */
    public boolean verifyOTP(String userInput) {
        return (Objects.equals(userInput, otp.toString()));
    }
}


