package ex7;

import java.time.LocalDateTime;
import java.util.Random;

public abstract class Paiement {
    private String nombreTransaction;
    private double montant;
    private LocalDateTime date;
    private PaimentStatut statut;
    private static final Random random = new Random();

    Paiement(double montant, LocalDateTime date, PaimentStatut statut) {
        this.nombreTransaction = "%d__transaction__%d".formatted(LocalDateTime.now().getNano(), random.nextInt(100000));
        this.montant = montant;
        this.date = date;
        this.statut = statut;
    }

    public String getNombreTransaction() {
        return nombreTransaction;
    }

    public double getMontant() {
        return montant;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public PaimentStatut getStatut() {
        return statut;
    }

    public abstract void effectuerPaiement(double montant);
}