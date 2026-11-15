package alehee.esterownik.Models.Options;

import alehee.esterownik.Models.Helpers.AttributeRange;
import alehee.esterownik.Validators.DoubleValidator;

public class MonitorOptions {
    private AttributeRange exhaustTempRange;
    private AttributeRange furnaceTempRange;

    public MonitorOptions() {
        this.exhaustTempRange = new AttributeRange(null, null);
        this.furnaceTempRange = new AttributeRange(null, null);
    }

    public void loadFurnaceTempRange() {
        Double low = DoubleValidator.TryParse(System.getenv("FURNACE_TEMP_LOW"));
        Double high = DoubleValidator.TryParse(System.getenv("FURNACE_TEMP_HIGH"));
        this.furnaceTempRange = new AttributeRange(low, high);
        System.out.println(" -> MonitorOptions:FurnaceTempRange: " +  this.furnaceTempRange);
    }

    public void loadExhaustTempRange() {
        Double low = DoubleValidator.TryParse(System.getenv("FURNACE_EXHAUST_TEMP_LOW"));
        Double high = DoubleValidator.TryParse(System.getenv("FURNACE_EXHAUST_TEMP_HIGH"));
        this.exhaustTempRange = new AttributeRange(low, high);
        System.out.println(" -> MonitorOptions:ExhaustTempRange: " +  this.exhaustTempRange);
    }

    public AttributeRange getExhaustTempRange() {
        return exhaustTempRange;
    }

    public AttributeRange getFurnaceTempRange() {
        return furnaceTempRange;
    }
}
