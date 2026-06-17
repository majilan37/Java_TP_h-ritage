package ex6;

public class Livre implements Empruntable {
    private String titre;
    private String auteur;
    private boolean emprunt;

    public Livre(String titre, String auteur, boolean emprunt) {
        this.titre = titre;
        this.auteur = auteur;
        this.emprunt = emprunt;
    }

    public String getTitre() {
        return titre;
    }

    public String getAuteur() {
        return auteur;
    }

    public boolean getEmprunt() {
        return emprunt;
    }

    @Override
    public void emprunter() {
        emprunt = true;
    }

    @Override
    public void retourner() {
        if (!emprunt) {
            System.out.println("Objet déja retournée");
        }
        emprunt = false;
    }

    @Override
    public String toString() {
        return "Liver (titre: %s, auteur: %s, emprunt: %b)".formatted(titre, auteur, emprunt);
    }
}
