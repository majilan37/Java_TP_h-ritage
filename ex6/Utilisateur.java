package ex6;

import java.util.Random;

public class Utilisateur {
    private String nom;
    private static final Random random = new Random();
    private static final String[] NOMS = {
            "John Smith",
            "Emily Johnson",
            "Michael Brown",
            "Sarah Davis",
            "David Wilson",
            "Olivia Martin",
            "James Anderson",
            "Sophia Thomas",
            "Daniel Moore",
            "Emma Taylor",
            "William Harris",
            "Charlotte White",
            "Benjamin Clark",
            "Amelia Lewis",
            "Henry Walker",
            "Mia Hall",
            "Alexander Young",
            "Evelyn King",
            "Matthew Wright",
            "Abigail Scott"
    };

    public Utilisateur(String nom) {
        this.nom = nom;
    }

    public String getNom() {
        return nom;
    }

    public void emprunterObjet(Empruntable objet) {
        objet.emprunter();
    }

    public static Utilisateur genereUtilisateurAleratoir() {
        String nom = NOMS[random.nextInt(NOMS.length)];
        return new Utilisateur(nom);
    }
}
