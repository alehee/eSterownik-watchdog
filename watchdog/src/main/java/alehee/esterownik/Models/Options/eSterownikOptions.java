package alehee.esterownik.Models.Options;

public class eSterownikOptions {
    private final String ipAddress;
    private final String username;
    private final String password;

    public eSterownikOptions(String ipAddress, String username, String password) {
        this.ipAddress = ipAddress;
        this.username = username;
        this.password = password;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }
}
