package ex3;

import java.util.Random;

public class Avion extends Vehicule {
    private String compagnie;
    private int vitesseMax;

    public Avion(String nom, double prix, String compagnie, int vitesseMax) {
        super(nom, prix);
        this.compagnie = compagnie;
        this.vitesseMax = vitesseMax;
    }

    public String getCompagnie() {
        return compagnie;
    }

    public int getVitesseMax() {
        return vitesseMax;
    }

    @Override
    public void emettreSon() {
        System.out.println("L'avion fait un bruit de moteur puissant.");
    }

    @Override
    public void afficherInformations() {
        super.afficherInformations();
        System.out.println("Compagnie: " + compagnie + ", " + "Vitesse maximale: " + vitesseMax);
    }

    public static Avion supplier() {
        final Random random = new Random();
        final String[] noms = {
                "Boeing", "Airbus", "Embraer",
                "Bombardier", "Gulfstream",
                "Dassault", "Cessna", "HondaJet"
        };

        final String[] modeles = {
                "737 MAX", "747-8", "777-300ER",
                "787 Dreamliner", "A320neo", "A350-900",
                "E190-E2", "Global 7500", "G650",
                "G700", "Falcon 8X", "Citation X+",
                "HondaJet Elite II"
        };

        return new Avion(noms[random.nextInt(noms.length)], random.nextDouble(1000, 10_000),
                modeles[random.nextInt(modeles.length)], random.nextInt(1000));
    }
}
