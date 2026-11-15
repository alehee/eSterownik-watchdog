package alehee.esterownik.Models;

public class eSterownikRegNode {
    private String tid;
    private Double value;

    public eSterownikRegNode(String tid, Double value) {
        this.tid = tid;
        this.value = value;
    }

    public String getTid() {
        return tid;
    }

    public Double getValue() {
        return value;
    }
}
