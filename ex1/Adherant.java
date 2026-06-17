package ex1;

public class Adherant extends Personne {
    private int numAdherent;

    public Adherant(String nom, String prenom, String email, String tel, int age, int numAdherent) {
        super(nom, prenom, email, tel, age);
        this.numAdherent = numAdherent;
    }

    @Override
    public String toString() {
        return "Adherant  { Nombre d'adherent %d }".formatted(numAdherent);
    }
}
