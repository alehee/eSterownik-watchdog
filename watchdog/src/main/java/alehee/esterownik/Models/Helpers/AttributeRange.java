package alehee.esterownik.Models.Helpers;

public class AttributeRange {
    private Double low;
    private Double high;

    public AttributeRange(Double low, Double high) {
        this.low = low;
        this.high = high;
    }

    public Double getLow() {
        return low;
    }

    public Double getHigh() {
        return high;
    }

    @Override
    public String toString() {
        return "Attribute range [low=" + low + ", high=" + high + "]";
    }
}
