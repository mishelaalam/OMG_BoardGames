package authentication;
import java.security.SecureRandom;

public class OTPGenerator {
    /**
     * Generates a 6-digit one-time password for 2FA
     * @return A string representing the one time password
     */
    protected static String generateOTP() {
        int otpLength = 6; // Defines the length of the OTP

        // Defines the characters that can be used to generate the OTP
        String validCharacters = "0123456789*&@$";

        /* Use SecureRandom for generating random numbers, since it produces unpredictable values and
        seeds itself using random data from the operating system, which allows for a secure source of entropy
         */
        SecureRandom secureRandom = new SecureRandom();

        StringBuilder otp = new StringBuilder(); // Create a StringBuilder for generating the OTP

        /* Use SecureRandom to obtain a random index number bounded by the length of validCharacters. This
        index is then used to obtain the corresponding character in the validCharacters string. This randomly chosen
        character is appended to the OTP string
         */
        for (int i = 0; i < otpLength; i++)
            otp.append(validCharacters.charAt(secureRandom.nextInt(validCharacters.length())));

        return otp.toString(); // Return the generated one-time password
    }
}
