package ex4;

public class Ingenieur extends Employe {
    private String specialite;
    final static int PERCENTAGE = 15;

    public Ingenieur(String nom, String prenom, String email, String telephone, double salaire, String specialite) {
        super(nom, prenom, email, telephone, salaire);
        this.specialite = specialite;
    }

    public String getSpecialite() {
        return specialite;
    }

    @Override
    public double calculerSalire() {
        double orginalSalaire = getSalaire();
        setSalaire(orginalSalaire + orginalSalaire * PERCENTAGE / 100);
        return getSalaire();
    }

    @Override
    public String toString() {
        return "Ingenieur: { nom: %s, prénom: %s, email: %s, telephone: %s, salaire: %.3f MAD, spécialité: %s }"
                .formatted(
                        super.getNom(), super.getPrenom(), super.getEmail(), super.getTelephone(), super.getSalaire(),
                        specialite);
    }
}
