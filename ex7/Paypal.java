package ex7;

import java.time.LocalDateTime;

public class Paypal extends Paiement {
    private String email;

    public Paypal(String email, double montant) {
        super(montant, LocalDateTime.now(), PaimentStatut.PENDING);
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public void effectuerPaiement(double montant) {
        System.out.println("Paiement effectuée avec succés en Paypal");

    }
}
