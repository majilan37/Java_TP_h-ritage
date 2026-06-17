package ex4;

public class Manager extends Employe {
    private String service;
    final static int PERCENTAGE = 20;

    public Manager(String nom, String prenom, String email, String telephone, double salaire, String service) {
        super(nom, prenom, email, telephone, salaire);
        this.service = service;
    }

    public String getService() {
        return service;
    }

    @Override
    public double calculerSalire() {
        double orginalSalaire = getSalaire();
        setSalaire(orginalSalaire + orginalSalaire * PERCENTAGE / 100);
        return getSalaire();
    }

    @Override
    public String toString() {

        return "Manager: { nom: %s, prénom: %s, email: %s, telephone: %s, salaire: %.3f MAD, service: %s }".formatted(
                super.getNom(), super.getPrenom(), super.getEmail(), super.getTelephone(), super.getSalaire(),
                service);
    }

}
