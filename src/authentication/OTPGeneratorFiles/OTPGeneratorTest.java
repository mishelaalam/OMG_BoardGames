//package authentication.OTPGeneratorFiles;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//
//import static org.junit.jupiter.api.Assertions.*;
//import static org.junit.jupiter.api.Assertions.assertInstanceOf;
//
//public class OTPGeneratorTest {
//    private OTPGenerator testOTPGenerator;
//
//    @BeforeEach
//    void setUp() {
//        testOTPGenerator = new OTPGenerator(); // Create a new OTP generator before each test
//    }
//
//    @Test
//    void testOTPTypeString() {
//        // Test that the return type when generating a one-time password is a String
//        assertInstanceOf(String.class, testOTPGenerator.generateOTP());
//    }
//
//    @Test
//    void testValidEmailSent() {
//        // Test that the return of sendOTP is true when a valid email address is given
//        assertTrue(testOTPGenerator.sendOTP("bob123@yahoo.com"));
//    }
//
//    @Test
//    void testInvalidEmailNotSent() {
//        // Test that the return of sendOTP is false when an invalid email address is given
//        assertFalse(testOTPGenerator.sendOTP("bob123"));
//    }
//
//    @Test
//    void checkUserInputValidOTP() {
//        String generatedOTP = testOTPGenerator.generateOTP(); // Obtain the generated OTP
//        // Assert that the return from verifying the OTP is true when the correct OTP is given as input
//        assertTrue(testOTPGenerator.verifyOTP(generatedOTP));
//    }
//
//    @Test
//    void checkUserInputInvalidOTP() {
//        /* Assert that the return from verifying the OTP is false when the incorrect OTP is given as input.
//        Note that the OTP will never use "//" as characters and must be of length 5
//         */
//        assertFalse(testOTPGenerator.verifyOTP("//"));
//    }
//}
