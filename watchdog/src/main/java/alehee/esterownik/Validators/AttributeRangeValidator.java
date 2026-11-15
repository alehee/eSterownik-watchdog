package alehee.esterownik.Validators;

import alehee.esterownik.Models.Helpers.AttributeRange;

public final class AttributeRangeValidator {
    public static Boolean isInRange(AttributeRange range, Double value) {
        if (range == null || (range.getLow() == null && range.getHigh() == null)) {
            return true;
        }
        else if (range.getLow() == null && range.getHigh() != null) {
            return value <= range.getHigh();
        }
        else if (range.getLow() != null && range.getHigh() == null) {
            return value >= range.getLow();
        }

        return value >= range.getLow() && value <= range.getHigh();
    }
}
