package ex3;

import java.util.Random;

public class Voiture extends Vehicule {
    private String modele;
    private int annee;

    public Voiture(String nom, double prix, String modele, int annee) {
        super(nom, prix);
        this.modele = modele;
        this.annee = annee;
    }

    public int getAnnee() {
        return annee;
    }

    public String getModele() {
        return modele;
    }

    @Override
    public void emettreSon() {
        System.out.println("La voiture vrombit.");
    }

    @Override
    public void afficherInformations() {
        super.afficherInformations();
        System.out.println("Modéle: " + modele + ", " + "Année: " + annee);
    }

    public static Voiture supplier() {
        final Random random = new Random();

        final String[] noms = {
                "Toyota Corolla",
                "Honda Civic",
                "BMW X5",
                "Audi A4",
                "Ford Mustang",
                "Yamaha MT-07",
                "Kawasaki Ninja 650",
                "Volvo FH16",
                "Scania R500",
                "Mercedes-Benz Citaro"
        };

        final String[] modeles = {
                "Corolla", "Civic", "X5", "A4",
                "Mustang", "C-Class", "MT-07",
                "Ninja 650", "FH16", "R500"
        };

        return new Voiture(noms[random.nextInt(noms.length)], random.nextDouble(10_000, 100_000),
                modeles[random.nextInt(modeles.length)], random.nextInt(2000, 2025));
    }
}
