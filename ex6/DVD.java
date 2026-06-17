package ex6;

public class DVD implements Empruntable {
    private String titre;
    private String realisateur;
    private boolean emprunt;

    public DVD(String titre, String realisateur, boolean emprunt) {
        this.titre = titre;
        this.realisateur = realisateur;
        this.emprunt = emprunt;
    }

    public String getTitre() {
        return titre;
    }

    public String getRealisateur() {
        return realisateur;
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
        emprunt = false;
    }

    @Override
    public String toString() {
        return "DVD (titre: %s, realisateur: %s, emprunt: %b)".formatted(titre, realisateur, emprunt);
    }
}
