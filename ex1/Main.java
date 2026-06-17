package ex1;

import java.util.Random;
import java.util.function.Supplier;
import java.util.stream.Stream;

@FunctionalInterface
interface PersonneFactory<T extends Personne> {
    T create(String nom, String prenom, String email, String tel, int age, int numPersonne);
}

public class Main {
    private static final String[] noms = { "Able", "Bob", "Charlie", "Donna", "Eve", "Fred" };
    private static final String[] prenoms = { "Norton", "Ohara", "Peterson", "Quincy", "Richardson", "Smith" };
    private static final String[] titres = { "The Hobbit", "1984", "To Kill a Mockingbird", "Pride and Prejudice",
            "The Great Gatsby", "Brave New World", "The Catcher in the Rye", "Jane Eyre", "Wuthering Heights",
            "The Lord of the Rings" };
    private static final Random random = new Random();

    static <T extends Personne> Supplier<T> personneSupplier(PersonneFactory<T> factory) {
        return () -> {
            String nom = noms[random.nextInt(noms.length)];
            String prenom = prenoms[random.nextInt(prenoms.length)];
            String email = "%s.%s@gmail.com".formatted(nom, prenom);
            String tel = "0" + random.nextLong(111111111, 999999999);
            int age = random.nextInt(19, 80);
            int numPersonne = random.nextInt(1000, 10000);

            return factory.create(nom, prenom, email, tel, age, numPersonne);
        };
    }

    public static void main(String[] args) {
        Supplier<Adherant> adherantSupplier = Main.personneSupplier(Adherant::new);
        Supplier<Auteur> auteurSupplier = Main.personneSupplier(Auteur::new);

        Adherant[] adherants = Stream.generate(adherantSupplier)
                .distinct()
                .limit(10)
                .toArray(Adherant[]::new);

        Auteur[] auteurs = Stream.generate(auteurSupplier)
                .distinct()
                .limit(10)
                .toArray(Auteur[]::new);

        Supplier<Livre> livreSupplier = () -> {
            int isbn = random.nextInt(9999);
            String titre = titres[random.nextInt(titres.length)];
            Auteur auteur = auteurs[random.nextInt(auteurs.length)];

            return new Livre(isbn, titre, auteur);
        };

        Livre[] livres = Stream.generate(livreSupplier)
                .limit(30)
                .toArray(Livre[]::new);

        // Afficher les info de l'adherant
        for (var adherant : adherants) {
            System.out.println(adherant);
        }

        // Afficher les info de l'auteur
        for (var auteur : auteurs) {
            System.out.println(auteur);
        }

        // Afficher les info des livers avec auteur
        for (var liver : livres) {
            System.out.println(liver);
        }

    }
}
