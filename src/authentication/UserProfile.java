package authentication;

public class UserProfile {
    private String username;
    private String password;
    private String email;
    private double eloScore;

    public UserProfile(String username, String password, String email, double eloScore) {
        this.username = username;
        this.password = password;
        this.email = email;
        this.eloScore = eloScore;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getEmail() {
        return email;
    }

    public double getEloScore() {
        return eloScore;
    }
}
