package ex3;

import java.util.stream.Stream;

public class Main {

    public static void main(String[] args) {
        Voiture[] voitures = Stream.generate(Voiture::supplier)
                .limit(10)
                .toArray(Voiture[]::new);

        for (Voiture voiture : voitures) {
            System.out.println("les voitures: ");
            voiture.emettreSon();
            voiture.afficherInformations();
            System.out.println("----------");
        }

        Moto[] motos = Stream.generate(Moto::supplier)
                .limit(10)
                .toArray(Moto[]::new);

        for (Moto moto : motos) {
            System.out.println("les motos: ");
            moto.emettreSon();
            moto.afficherInformations();
            System.out.println("----------");
        }

        Avion[] avions = Stream.generate(Avion::supplier)
                .limit(10)
                .toArray(Avion[]::new);

        for (Avion avion : avions) {
            System.out.println("Les avions: ");
            avion.emettreSon();
            avion.afficherInformations();
            System.out.println("----------");
        }
    }
}
