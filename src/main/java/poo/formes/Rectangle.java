package poo.formes;

/** Un rectangle immuable : largeur et hauteur fixees a la construction. */
public class Rectangle extends Forme {

    private final double largeur;
    private final double hauteur;

    public Rectangle(double largeur, double hauteur) {
        super("rectangle");
        if (largeur <= 0 || hauteur <= 0) {
            throw new IllegalArgumentException("dimension negative ou nulle");
        }
        this.largeur = largeur;
        this.hauteur = hauteur;
    }

    @Override
    public double surface() {
        return largeur * hauteur;
    }

    @Override
    public double perimetre() {
        return 2 * (largeur + hauteur);
    }
}
