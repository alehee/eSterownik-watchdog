package alehee.esterownik.Services.Intefraces;

public interface ICache {
    String tryGetEntry(String key);
    void putEntry(String key, String value);
}
