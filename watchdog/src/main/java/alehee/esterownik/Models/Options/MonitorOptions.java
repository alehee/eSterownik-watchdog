package alehee.esterownik.Models.Options;

import alehee.esterownik.Env;
import alehee.esterownik.Models.Helpers.AttributeRange;
import alehee.esterownik.Validators.DoubleValidator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MonitorOptions {
    private final static Logger logger = LoggerFactory.getLogger(MonitorOptions.class);
    private AttributeRange exhaustTempRange;
    private AttributeRange furnaceTempRange;

    public MonitorOptions() {
        this.exhaustTempRange = new AttributeRange(null, null);
        this.furnaceTempRange = new AttributeRange(null, null);
    }

    public void loadFurnaceTempRange() {
        Double low = DoubleValidator.TryParse(Env.dotenv.get("FURNACE_TEMP_LOW"));
        Double high = DoubleValidator.TryParse(Env.dotenv.get("FURNACE_TEMP_HIGH"));
        this.furnaceTempRange = new AttributeRange(low, high);
        logger.info("FurnaceTempRange: {}", this.furnaceTempRange);
    }

    public void loadExhaustTempRange() {
        Double low = DoubleValidator.TryParse(Env.dotenv.get("FURNACE_EXHAUST_TEMP_LOW"));
        Double high = DoubleValidator.TryParse(Env.dotenv.get("FURNACE_EXHAUST_TEMP_HIGH"));
        this.exhaustTempRange = new AttributeRange(low, high);
        logger.info("ExhaustTempRange: {}", this.exhaustTempRange);
    }

    public AttributeRange getExhaustTempRange() {
        return exhaustTempRange;
    }

    public AttributeRange getFurnaceTempRange() {
        return furnaceTempRange;
    }
}
