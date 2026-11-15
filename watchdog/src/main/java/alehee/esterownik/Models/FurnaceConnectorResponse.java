package alehee.esterownik.Models;

public class FurnaceConnectorResponse {
    private Double furnaceTemperature;
    private Double exhaustTemperature;

    public FurnaceConnectorResponse() {
        furnaceTemperature = null;
        exhaustTemperature = null;
    }

    public FurnaceConnectorResponse(Double furnaceTemperature, Double exhaustTemperature) {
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

    public String toString(String languageCode) {
        if (languageCode.equals("pl")) {
            return "Kocioł:"+furnaceTemperature+"°C, Spaliny:"+exhaustTemperature+"°C";
        }
        return "Furnace:"+furnaceTemperature+"°C, Exhaust:"+exhaustTemperature+"°C";
    }
}
