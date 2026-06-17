package ex5;

import java.util.Random;

public class Rectangle extends Figure {
    private double longueur;
    private double largeur;

    public Rectangle(String nom, double longueur, double largeur) {
        this.nom = nom;
        this.longueur = longueur;
        this.largeur = largeur;
    }

    @Override
    public double calculerAir() {
        return longueur * largeur;
    }

    @Override
    public double calculerPerimetre() {
        return 2 * (longueur + largeur);
    }

    @Override
    public void afficherDetails() {
        System.out.printf("Rectangle { nom: %s, longueur: %.2f, largeur: %.2f }".formatted(nom, longueur, largeur));
    }

    public static Rectangle generateRandomRectangle() {
        final Random random = new Random();
        final String[] noms = {
                "Rectangle A",
                "Rectangle B",
                "Rectangle C",
                "Rectangle D",
                "Rectangle E",
                "Rectangle F",
                "Rectangle G",
                "Rectangle H",
                "Rectangle I",
                "Rectangle J"
        };

        return new Rectangle(noms[random.nextInt(noms.length)], random.nextDouble(10d, 100d),
                random.nextDouble(10d, 1000d));
    }
}
