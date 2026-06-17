package ex5;

import java.util.Random;

public class Cercle extends Figure {
    private double rayon;

    public Cercle(String nom, double rayon) {
        this.nom = nom;
        this.rayon = rayon;
    }

    @Override
    public double calculerAir() {
        return Math.PI * Math.pow(rayon, 2);
    }

    @Override
    public double calculerPerimetre() {
        return 2 * Math.PI * rayon;
    }

    @Override
    public void afficherDetails() {
        System.out.printf("Cercle: { nom: %s, rayon: %.2f }", this.nom, this.rayon);
    }

    public static Cercle generateRandomCircle() {
        final Random random = new Random();
        final String[] noms = {
                "Cercle A",
                "Cercle B",
                "Cercle C",
                "Cercle D",
                "Cercle E",
                "Cercle F",
                "Cercle G",
                "Cercle H",
                "Cercle I",
                "Cercle J"
        };

        return new Cercle(noms[random.nextInt(noms.length)], random.nextDouble(10d, 100d));
    }
}
