package alehee.esterownik.Validators;

public final class DoubleValidator {
    public static Double TryParse(String value) {
        try {
            return Double.parseDouble(value);
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
