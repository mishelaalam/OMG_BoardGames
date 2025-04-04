package authentication;

public class EmailOTP {
    private final String email;
    private final String code;

    public EmailOTP(String email, String code) {
        this.email = email;
        this.code = code;
    }

    public String getEmail() {
        return email;
    }

    public String getCode() {
        return code;
    }
}
