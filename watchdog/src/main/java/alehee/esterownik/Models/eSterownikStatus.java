package alehee.esterownik.Models;

import java.time.Instant;

public class eSterownikStatus {
    private Instant timestamp;
    private Double exhaustTemperature;

    public eSterownikStatus(Double exhaustTemperature) {
        this.timestamp = Instant.now();
        this.exhaustTemperature = exhaustTemperature;
    }

    @Override
    public String toString() {
        return "exhaustTemperature=" + exhaustTemperature + ", timestamp=" + timestamp;
    }
}
