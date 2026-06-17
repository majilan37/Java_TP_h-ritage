package ex1;

public class Livre {
    private int isbn;
    private String titre;
    private Auteur auteur;

    public Livre(int isbn, String titre, Auteur auteur) {
        this.isbn = isbn;
        this.titre = titre;
        this.auteur = auteur;
    }

    @Override
    public String toString() {
        return "Livre { isbn: %d, titre: %s, auteur: { nom: %s, prénom: %s, age: %d } }".formatted(isbn, titre,
                auteur.getNom(),
                auteur.getPrenom(), auteur.getAge());
    }
}
