package alehee.esterownik.Services;

import alehee.esterownik.Models.Cache.CacheEntry;
import alehee.esterownik.Services.Intefraces.ICache;

import java.util.HashMap;

public final class CacheService implements ICache {
    private static CacheService _instance;
    private HashMap<String, CacheEntry> _entries;

    private CacheService() {
        _entries = new HashMap<>();
    }

    public static CacheService getInstance() {
        if (_instance == null) {
            _instance = new CacheService();
        }
        return _instance;
    }

    @Override
    public String tryGetEntry(String key) {
        if (!_entries.containsKey(key)) {
            return null;
        }
        else if (_entries.get(key).isExpired()) {
            _entries.remove(key);
            return null;
        }

        return _entries.get(key).getValue();
    }

    @Override
    public void putEntry(String key, String value) {
        if (key == null || value == null) {
            throw new NullPointerException();
        }
        if (!_entries.containsKey(key)) {
            _entries.remove(key);
        }
        _entries.put(key, new CacheEntry(value));
    }
}
