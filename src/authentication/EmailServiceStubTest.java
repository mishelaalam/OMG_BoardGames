//package authentication;
//
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//
//import java.util.HashMap;
//import java.util.Map;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//class EmailServiceStubTest {
//    private EmailServiceStub emailServiceStub;
//
//    @BeforeEach
//    void setUp() {
//        emailServiceStub = new EmailServiceStub();
//    }
//
//    @Test
//    void sendEmailViaOTPCheck(){
//        EmailServiceStub emailServiceStub = new EmailServiceStub();
//        EmailOTP otp = new EmailOTP("NOOOOOOO@ooooo.com", "Code: 114514");
//
//        String subject = "OTP Check, verify your identity";
//        String body = "Enter your OTP to continue: " + otp.getCode();
//
//        assertTrue(emailServiceStub.sendEmailViaOTP(otp, subject, body));
//    }
//
//    @Test
//    void checkValidEmail() {
//        assertTrue(EmailServiceStub.checkValidEmail("test@test.com"));
//        assertTrue(EmailServiceStub.checkValidEmail("kkk@111.com"));
//
//        assertFalse(EmailServiceStub.checkValidEmail("test@@Opstest.com"));
//        assertFalse(EmailServiceStub.checkValidEmail("  "));
//        assertFalse(EmailServiceStub.checkValidEmail("adsfaadfOps.com"));
//        assertFalse(EmailServiceStub.checkValidEmail("sadfjkosdsdgjs"));
//        assertFalse(EmailServiceStub.checkValidEmail("adsfaad@@@@@@@@@@@fOps.com"));
//        assertFalse(EmailServiceStub.checkValidEmail(".com"));
//    }
//
//    @Test
//    void sendEmail() {
//        assertTrue(EmailServiceStub.sendEmail("uofc@gmail.com", "You are fired!", "Just kidding," +
//                "April fool"));
//        assertFalse(EmailServiceStub.sendEmail("ufcgmail.com", "Error", "another" +
//                "Error"));
//        assertFalse(EmailServiceStub.sendEmail("   ", "  ", "  "));
//    }
//}