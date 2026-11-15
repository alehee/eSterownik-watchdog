package alehee.esterownik.Models.Responses;

public class eSterownikResponse {
    private Double furnaceTemperature;
    private Double exhaustTemperature;

    public eSterownikResponse() {
        furnaceTemperature = null;
        exhaustTemperature = null;
    }

    public eSterownikResponse(Double furnaceTemperature, Double exhaustTemperature) {
        this.furnaceTemperature = furnaceTemperature;
        this.exhaustTemperature = exhaustTemperature;
    }

    public Double getFurnaceTemperature() {
        return furnaceTemperature;
    }

    public Double getExhaustTemperature() {
        return exhaustTemperature;
    }

    public void setFurnaceTemperature(Double furnaceTemperature) {
        this.furnaceTemperature = furnaceTemperature;
    }

    public void setExhaustTemperature(Double exhaustTemperature) {
        this.exhaustTemperature = exhaustTemperature;
    }

    @Override
    public String toString() {
        return "furnaceTemperature=" + furnaceTemperature + ", exhaustTemperature=" + exhaustTemperature;
    }
}
