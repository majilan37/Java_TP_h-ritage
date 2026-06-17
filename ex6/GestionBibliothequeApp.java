package ex6;

import java.util.Collections;
import java.util.Random;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;

interface Factory<T extends Empruntable> {
    T create(String titre, String auteur, boolean emprunt);
}

public class GestionBibliothequeApp {
    private static final Random random = new Random();
    private static final String[] titres = {
            "The Silent Forest",
            "Journey to Mars",
            "The Lost Kingdom",
            "Ocean of Dreams",
            "The Last Guardian",
            "Shadow of the Phoenix",
            "Beyond the Horizon",
            "The Crystal Tower",
            "Secrets of the Ancient World",
            "The Time Traveler"
    };

    private static final String[] auteurs = {
            "John Smith",
            "Emily Johnson",
            "Michael Brown",
            "Sarah Davis",
            "David Wilson",
            "Olivia Martin",
            "James Anderson",
            "Sophia Thomas",
            "Daniel Moore",
            "Emma Taylor"
    };

    private static <T extends Empruntable> Supplier<T> supplier(Factory<T> factory) {

        return () -> factory.create(titres[random.nextInt(titres.length)], auteurs[random.nextInt(auteurs.length)],
                false);
    }

    public static void main(String[] args) {

        Utilisateur[] utilisateurs = Stream.generate(() -> Utilisateur.genereUtilisateurAleratoir())
                .limit(10)
                .toArray(Utilisateur[]::new);

        Random random = new Random();

        Stream.concat(
                Stream.generate(supplier(Livre::new)).limit(10),
                Stream.generate(supplier(DVD::new)).limit(10))
                // Convert the stream to list then shuffle it then converting back to a stream
                .collect(Collectors.collectingAndThen(Collectors.toList(), list -> {
                    Collections.shuffle(list);
                    return list.stream();
                }))
                .forEach((e) -> {
                    if (random.nextBoolean()) {
                        System.out.println("Element Empruntée: " + e);
                        Utilisateur utilisateur = utilisateurs[random.nextInt(utilisateurs.length)];
                        utilisateur.emprunterObjet(e);
                    }

                    if (random.nextBoolean()) {
                        System.out.println("Element Retournée: " + e);
                        e.retourner();
                    }

                });

    }
}
