package alehee.esterownik.Models.Options;

import org.javatuples.Pair;

public class MonitorOptions {
    private Pair<Double, Double> exhaustTempRange;
    private Pair<Double, Double> furnaceTempRange;

    public MonitorOptions() {
        this.exhaustTempRange = null;
        this.furnaceTempRange = null;
    }

    public Pair<Double, Double> getExhaustTempRange() {
        return exhaustTempRange;
    }

    public void setExhaustTempRange(Pair<Double, Double> exhaustTempRange) {
        this.exhaustTempRange = exhaustTempRange;
    }

    public Pair<Double, Double> getFurnaceTempRange() {
        return furnaceTempRange;
    }

    public void setFurnaceTempRange(Pair<Double, Double> furnaceTempRange) {
        this.furnaceTempRange = furnaceTempRange;
    }
}
