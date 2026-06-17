package ex7;

public enum PaimentStatut {

    PENDING("pending"),
    COMPLETED("completed"),
    FAILED("failed"),
    REFUNDED("refunded"),
    CANCELLED("cancelled");

    private String statut;

    PaimentStatut(String statut) {
        this.statut = statut;
    };

    public String statut() {
        return statut;
    }
}
