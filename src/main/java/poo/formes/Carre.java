package poo.formes;

/**
 * La correction du piege : le carre est une forme a part entiere, il n'herite PAS du rectangle.
 * Immuable, il ne peut pas promettre « largeur et hauteur modifiables separement ».
 */
public class Carre extends Forme {

    private final double cote;

    public Carre(double cote) {
        super("carre");
        if (cote <= 0) {
            throw new IllegalArgumentException("dimension negative ou nulle");
        }
        this.cote = cote;
    }

    @Override
    public double surface() {
        return cote * cote;
    }

    @Override
    public double perimetre() {
        return 4 * cote;
    }
}
