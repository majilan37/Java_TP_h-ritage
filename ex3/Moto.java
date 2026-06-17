package ex3;

import java.util.Random;

public class Moto extends Vehicule {
    private String marque;
    private int puissance;

    public Moto(String nom, double prix, String marque, int puissance) {
        super(nom, prix);
        this.marque = marque;
        this.puissance = puissance;
    }

    public String getMarque() {
        return marque;
    }

    public int getPuissance() {
        return puissance;
    }

    @Override
    public void emettreSon() {
        System.out.println("La moto rugit.");
    }

    @Override
    public void afficherInformations() {
        super.afficherInformations();
        System.out.println("Marque: " + marque + ", " + "Puissance: " + puissance);
    }

    public static Moto supplier() {
        final Random random = new Random();

        final String[] noms = {
                "Yamaha", "Honda", "Kawasaki", "Suzuki",
                "Ducati", "BMW", "KTM"
        };

        final String[] modeles = {
                "MT-07", "MT-09", "YZF-R1", "CB500F",
                "CBR600RR", "Ninja 650", "Z900",
                "GSX-R750", "Hayabusa", "Monster 937",
                "Panigale V4", "S1000RR", "Duke 390"
        };

        return new Moto(
                noms[random.nextInt(noms.length)], random.nextDouble(1000, 10_000),
                modeles[random.nextInt(modeles.length)], random.nextInt(1000));
    }
}
