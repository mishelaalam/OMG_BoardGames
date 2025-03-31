package authentication.OTPGeneratorFiles;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class OTPGeneratorTest {
    private OTPGenerator testOTPGenerator;

    @BeforeEach
    void setUp() {
        testOTPGenerator = new OTPGenerator(); // Create a new OTP generator before each test
    }

    @Test
    void testOTPTypeString() {
        // Test that the return type when generating a one-time password is a String
        assertInstanceOf(String.class, testOTPGenerator.generateOTP());
    }

    @Test
    void testValidEmailSent() {
        // Test that the return of sendOTP is true when a valid email address is given
        assertTrue(testOTPGenerator.sendOTP("bob123@yahoo.com"));
    }
}
