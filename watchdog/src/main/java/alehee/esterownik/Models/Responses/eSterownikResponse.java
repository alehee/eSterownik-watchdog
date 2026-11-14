package alehee.esterownik.Models.Responses;

public class eSterownikResponse {
    private Double exhaustTemperature;

    public  eSterownikResponse(Double exhaustTemperature) {
        this.exhaustTemperature = exhaustTemperature;
    }

    public Double getExhaustTemperature() {
        return exhaustTemperature;
    }
}
