package alehee.esterownik.Models.Options;

public class eSterownikOptions {
    private final String ipAddress;
    private final String username;
    private final String password;
    private final Double exhaustTempLow;

    public eSterownikOptions(String ipAddress, String username, String password,  Double exhaustTempLow) {
        this.ipAddress = ipAddress;
        this.username = username;
        this.password = password;
        this.exhaustTempLow = exhaustTempLow;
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

    public Double getExhaustTempLow() {
        return exhaustTempLow;
    }
}
