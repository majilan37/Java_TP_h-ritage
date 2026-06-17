package ex7;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class CarteCredit extends Paiement {
    private String nomTitulaire;
    private String numeroCarte;
    private LocalDate dateExpiration;
    private String codeAuthorization;

    public CarteCredit(String nomTitulaire, String numeroCarte, LocalDate dateExpiration, String codeAuthorization,
            double montant) {

        super(montant, LocalDateTime.now(), PaimentStatut.PENDING);
        this.nomTitulaire = nomTitulaire;
        this.numeroCarte = numeroCarte;
        this.dateExpiration = dateExpiration;
        this.codeAuthorization = codeAuthorization;
    }

    public String getNumeroCarte() {
        return numeroCarte;
    }

    public LocalDate getDateExpiration() {
        return dateExpiration;
    }

    public String getNomTitulaire() {
        return nomTitulaire;
    }

    public String getCodeAuthorization() {
        return codeAuthorization;
    }

    public void setNumeroCarte(String numeroCarte) {
        this.numeroCarte = numeroCarte;
    }

    public void setNomTitulaire(String nomTitulaire) {
        this.nomTitulaire = nomTitulaire;
    }

    public void setDateExpiration(LocalDate dateExpiration) {
        this.dateExpiration = dateExpiration;
    }

    public void setCodeAuthorization(String codeAuthorization) {
        this.codeAuthorization = codeAuthorization;
    }

    @Override
    public void effectuerPaiement(double montant) {
        System.out.println("Paiement effectuée avec succés en Carte Credit");
    }
}
