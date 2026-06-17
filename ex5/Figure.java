package ex5;

public abstract class Figure {
    protected String nom;

    public String getNom() {
        return nom;
    }

    public abstract double calculerAir();

    public abstract double calculerPerimetre();

    public abstract void afficherDetails();
}
