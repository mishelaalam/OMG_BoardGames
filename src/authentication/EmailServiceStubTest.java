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

// @Test
//public void testCheckExistingEmail_EmailNotFound() {
//  Map<String, List<String>> database = new HashMap<>();
//  UserProfile testUser = new UserProfile();
//
//  boolean result = testUser.checkExistingEmail("test@does_not_exist.com", database);
//  assertFalse(result);
//}

//@Test
//public void testCheckExistingEmail_EmailFound() {
//  Map<String, List<String>> database = new HashMap<>();
//  database.put("test@does_exist.com", new ArrayList<>());
//  UserProfile testUser = new UserProfile();

//  boolean result = testUser.checkExistingEmail("test@does_exist.com", database);
//  assertTrue(result);
//}

//@Test
//public void testCheckExistingEmail_NullDatabase() {
//  UserProfile testUser = new UserProfile();
//
//  try {
//      testUser.checkExistingEmail("test@null_example.com", null);
//      fail("NullPointerException was not thrown");
//  } catch (NullPointerException e) {
//      //
//  }
//}

//@Test
//public void testCheckExistingEmail_EmptyEmail() {
//  Map<String, List<String>> database = new HashMap<>();
//  UserProfile testUser = new UserProfile();
//
//  try {
//      testUser.checkExistingEmail("", database);
//      fail("NullPointerException was not thrown");
//  } catch (NullPointerException e) {
//      //
//  }
//}

//@Test
//public void testCheckExistingUsername_NullUsername() {
//   Map<String, List<String>> database = new HashMap<>();
//  UserProfile testUser = new UserProfile();
//  try {
//      testUser.checkExistingUsername(null, database);
//      fail("NullPointerException was not thrown");
//  } catch (NullPointerException e) {
//      //
//   }
//}

//@Test
//public void testCheckExistingUsername_EmptyUsername() {
//  Map<String, List<String>> database = new HashMap<>();
//  UserProfile testUser = new UserProfile();
//  try {
//    testUser.checkExistingUsername("", database);
//       fail("NullPointerException was not thrown");
//  } catch (NullPointerException e) {
//      //
//  }
//}

//@Test
//public void testCheckExistingUsername_UsernameNotFound() {
//  Map<String, List<String>> database = new HashMap<>();
//  UserProfile testUser = new UserProfile();
//
//  boolean result = testUser.checkExistingUsername("testuser", database);
//  assertFalse(result);
//}

//@Test
//public void testCheckExistingUsername_UsernameFound() {
//  Map<String, List<String>> database = new HashMap<>();
//  database.put("testuser", new ArrayList<>());
//  UserProfile testUser = new UserProfile();
//
//  boolean result = testUser.checkExistingUsername("testuser", database);
//  assertTrue(result);
//}

//@Test
//public void testCheckExistingUsername_NullDatabase() {
//  try {
//      UserProfile testUser = new UserProfile();
//
//      testUser.checkExistingUsername("testuser", null);
//      fail("NullPointerException was not thrown");
//  } catch (NullPointerException e) {
//      //
//  }
//}
//}