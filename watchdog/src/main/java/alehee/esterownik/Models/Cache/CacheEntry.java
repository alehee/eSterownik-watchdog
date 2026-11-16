package alehee.esterownik.Models.Cache;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

public class CacheEntry {
    private final String value;
    private final Instant ttl;

    public CacheEntry(String value) {
        this.value = value;
        int TTL_HOURS = 1;
        this.ttl = Instant.now().plus(TTL_HOURS, ChronoUnit.HOURS);
    }

    public String getValue() {
        return value;
    }

    public boolean isExpired() {
        return false; //Disabled: Instant.now().isAfter(ttl);
    }
}
